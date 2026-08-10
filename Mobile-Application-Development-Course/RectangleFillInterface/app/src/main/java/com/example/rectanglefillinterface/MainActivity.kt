package com.example.rectanglefillinterface

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rectanglefillinterface.ui.theme.RectangleFillInterfaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RectangleFillInterfaceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RectangleFillGame(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

data class CellData(val number: Int?, val color: Color?)

data class CellState(
    val number: Int?,
    val numberColor: Color?,
    var filled: Boolean = false,
    var fillColor: Color? = null,
    var selected: Boolean = false
)

val initialGameGrid = listOf(
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(28, Color(0xFF3398FF)), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(2, Color(0xFF3398FF)),
        CellData(null, null), CellData(null, null), CellData(1, Color(0xFF999999)), CellData(null, null), CellData(null, null)),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(2, Color(0xFF999999)),
        CellData(null, null), CellData(2, Color(0xFF999999)), CellData(2, Color(0xFF3398FF)), CellData(null, null), CellData(null, null)),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(24, Color(0xFF3398FF)), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(4, Color(0xFF3398FF)), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(1, Color.Black), CellData(null, null), CellData(null, null), CellData(6, Color(0xFF3398FF))),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(6, Color.Gray), CellData(null, null),
        CellData(null, null), CellData(1, Color.Gray), CellData(null, null), CellData(4, Color.Black), CellData(1, Color.Black)),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(4, Color(0xFF3398FF)), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(1, Color.Black), CellData(2, Color.Black), CellData(null, null), CellData(null, null), CellData(null, null)),
    listOf(CellData(null, null), CellData(9, Color(0xFF3398FF)), CellData(null, null), CellData(null, null), CellData(1, Color(0xFF3398FF)),
        CellData(1, Color.Gray), CellData(1, Color.Black), CellData(1, Color.Gray), CellData(null, null), CellData(null, null),
        CellData(10, Color(0xFF3398FF)), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(1, Color.Gray), CellData(null, null), CellData(1, Color.Black), CellData(3, Color(0xFF3398FF)), CellData(null, null)),
    listOf(CellData(4, Color(0xFF3398FF)), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(5, Color.Red), CellData(null, null), CellData(3, Color.Gray), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, Color.Black), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null)),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(2, Color(0xFF3398FF)),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(3, Color.Gray), CellData(4, Color(0xFF3398FF)), CellData(null, null), CellData(18, Color.Gray), CellData(null, null),
        CellData(1, Color.Gray), CellData(1, Color.Black), CellData(2, Color(0xFF3398FF)), CellData(null, null), CellData(null, null)),
    listOf(CellData(null, null), CellData(1, Color.Gray), CellData(1, Color.Black), CellData(1, Color.Gray), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(9, Color(0xFF3398FF)), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(1, Color.Black), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null)),
    listOf(CellData(2, Color.Red), CellData(null, null), CellData(null, null), CellData(3, Color.Gray), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(4, Color(0xFF3398FF)), CellData(null, null),
        CellData(4, Color.Gray), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(1, Color(0xFF3398FF)), CellData(null, null), CellData(6, Color(0xFF3398FF)), CellData(null, null), CellData(8, Color(0xFF3398FF))),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(6, Color.Gray), CellData(null, null),
        CellData(1, Color(0xFF3398FF)), CellData(2, Color.Gray), CellData(null, null), CellData(1, Color.Red), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(4, Color.Gray), CellData(1, Color(0xFF3398FF)), CellData(null, null)),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(1, Color.Gray), CellData(1, Color.Black), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(1, Color(0xFF3398FF)), CellData(2, Color.Gray), CellData(null, null), CellData(1, Color.Red),
        CellData(null, null), CellData(null, null), CellData(3, Color.Black), CellData(2, Color.Gray), CellData(null, null)),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(4, Color(0xFF3398FF)),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(2, Color.Gray), CellData(null, null), CellData(1, Color.Gray)),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(8, Color(0xFF3398FF)), CellData(5, Color(0xFF3398FF)),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(12, Color.Gray), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(8, Color(0xFF3398FF)),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null)),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(3, Color.Black), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(1, Color.Gray), CellData(null, null), CellData(2, Color(0xFF3398FF)),
        CellData(6, Color(0xFF3398FF)), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null)),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(10, Color.Black), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(1, Color.Black), CellData(null, null), CellData(2, Color.Gray),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null)),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(1, Color(0xFF3398FF)), CellData(null, null), CellData(null, null), CellData(2, Color(0xFF3398FF)), CellData(4, Color.Gray),
        CellData(null, null), CellData(7, Color.Gray), CellData(1, Color.Red), CellData(null, null), CellData(2, Color.Black),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null)),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(2, Color(0xFF3398FF)), CellData(null, null), CellData(1, Color.Black), CellData(null, null), CellData(null, null),
        CellData(1, Color.Gray), CellData(null, null), CellData(2, Color(0xFF3398FF)), CellData(1, Color.Black), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null)),
    listOf(CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(10, Color(0xFF3398FF)), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(28, Color(0xFF3398FF)), CellData(null, null), CellData(null, null)),
    listOf(CellData(null, null), CellData(30, Color(0xFF3398FF)), CellData(null, null), CellData(null, null), CellData(null, null),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(6, Color(0xFF3398FF)),
        CellData(2, Color(0xFF3398FF)), CellData(1, Color(0xFF3398FF)), CellData(1, Color.Gray), CellData(2, Color(0xFF3398FF)), CellData(3, Color(0xFF3398FF)),
        CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null), CellData(null, null)),
)

@Composable
fun RectangleFillGame(modifier: Modifier = Modifier) {
    val cellSize = 24.dp
    
    val gridState = remember {
        mutableStateListOf<MutableList<CellState>>().apply {
            initialGameGrid.forEach { row ->
                add(mutableStateListOf<CellState>().apply {
                    row.forEach { cell ->
                        add(CellState(cell.number, cell.color))
                    }
                })
            }
        }
    }

    var startRow by remember { mutableStateOf(-1) }
    var startCol by remember { mutableStateOf(-1) }
    var currentRow by remember { mutableStateOf(-1) }
    var currentCol by remember { mutableStateOf(-1) }
    var isDragging by remember { mutableStateOf(false) }
    
    var showDialog by remember { mutableStateOf(false) }
    var dialogMessage by remember { mutableStateOf("") }

    fun clearSelection() {
        gridState.forEach { row ->
            row.forEachIndexed { c, cell ->
                row[c] = cell.copy(selected = false)
            }
        }
        startRow = -1
        startCol = -1
        currentRow = -1
        currentCol = -1
        isDragging = false
    }

    fun updateSelection(newRow: Int, newCol: Int) {
        gridState.forEach { row ->
            row.forEachIndexed { c, cell ->
                row[c] = cell.copy(selected = false)
            }
        }
        
        if (startRow != -1 && startCol != -1 && newRow != -1 && newCol != -1) {
            val minRow = minOf(startRow, newRow)
            val maxRow = maxOf(startRow, newRow)
            val minCol = minOf(startCol, newCol)
            val maxCol = maxOf(startCol, newCol)
            
            for (r in minRow..maxRow) {
                for (c in minCol..maxCol) {
                    if (r < gridState.size && c < gridState[r].size) {
                        val cell = gridState[r][c]
                        if (!cell.filled) {
                            gridState[r][c] = cell.copy(selected = true)
                        }
                    }
                }
            }
        }
    }

    fun fillRectangle() {
        if (startRow == -1 || startCol == -1 || currentRow == -1 || currentCol == -1) {
            clearSelection()
            return
        }
        
        val minRow = minOf(startRow, currentRow)
        val maxRow = maxOf(startRow, currentRow)
        val minCol = minOf(startCol, currentCol)
        val maxCol = maxOf(startCol, currentCol)
        
        val width = maxCol - minCol + 1
        val height = maxRow - minRow + 1
        val cellCount = width * height
        
        var hintNumber: Int? = null
        var hintColor: Color? = null
        var hintCount = 0
        
        for (r in minRow..maxRow) {
            for (c in minCol..maxCol) {
                if (r < gridState.size && c < gridState[r].size) {
                    val cell = gridState[r][c]
                    if (cell.number != null) {
                        hintNumber = cell.number
                        hintColor = cell.numberColor
                        hintCount++
                    }
                    if (cell.filled) {
                        clearSelection()
                        dialogMessage = "所选区域包含已填充的单元格"
                        showDialog = true
                        return
                    }
                }
            }
        }
        
        if (hintCount != 1) {
            clearSelection()
            dialogMessage = "所选区域必须且只能包含一个提示数字"
            showDialog = true
            return
        }
        
        if (hintNumber != null && hintNumber == cellCount) {
            for (r in minRow..maxRow) {
                for (c in minCol..maxCol) {
                    if (r < gridState.size && c < gridState[r].size) {
                        val cell = gridState[r][c]
                        gridState[r][c] = cell.copy(
                            filled = true,
                            fillColor = hintColor ?: Color(0xFF3398FF),
                            selected = false
                        )
                    }
                }
            }
        } else {
            clearSelection()
            dialogMessage = "矩形大小与提示数字不匹配"
            showDialog = true
        }
        
        startRow = -1
        startCol = -1
        currentRow = -1
        currentCol = -1
        isDragging = false
    }

    Column(
        modifier = modifier.fillMaxSize().background(Color(0xFFF5F5F5)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(Color(0xFF3398FF)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "矩形填图",
                fontSize = 20.sp,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .fillMaxSize()
                .wrapContentSize(Alignment.Center)
        ) {
            Box(
                modifier = Modifier
                    .background(Color.White)
                    .padding(4.dp)
                    .pointerInput(Unit) {
                        detectDragGestures(
                            onDragStart = { offset ->
                                val cellUnit = (cellSize + 1.dp).toPx()
                                val col = (offset.x / cellUnit).toInt()
                                val row = (offset.y / cellUnit).toInt()
                                
                                if (row >= 0 && row < gridState.size && col >= 0 && col < gridState[row].size) {
                                    isDragging = true
                                    startRow = row
                                    startCol = col
                                    currentRow = row
                                    currentCol = col
                                    updateSelection(row, col)
                                }
                            },
                            onDrag = { change: PointerInputChange, _ ->
                                if (isDragging && startRow != -1 && startCol != -1) {
                                    val cellUnit = (cellSize + 1.dp).toPx()
                                    val col = (change.position.x / cellUnit).toInt()
                                    val row = (change.position.y / cellUnit).toInt()
                                    
                                    if (row >= 0 && row < gridState.size && col >= 0 && col < gridState[row].size) {
                                        currentRow = row
                                        currentCol = col
                                        updateSelection(row, col)
                                    }
                                }
                            },
                            onDragEnd = {
                                fillRectangle()
                            },
                            onDragCancel = {
                                clearSelection()
                            }
                        )
                    }
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onTap = { offset ->
                                val cellUnit = (cellSize + 1.dp).toPx()
                                val col = (offset.x / cellUnit).toInt()
                                val row = (offset.y / cellUnit).toInt()
                                
                                if (row >= 0 && row < gridState.size && col >= 0 && col < gridState[row].size) {
                                    isDragging = true
                                    startRow = row
                                    startCol = col
                                    currentRow = row
                                    currentCol = col
                                    updateSelection(row, col)
                                    fillRectangle()
                                }
                            }
                        )
                    }
            ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(1.dp)
            ) {
                gridState.forEach { row ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(1.dp)
                    ) {
                        row.forEach { cell ->
                            val backgroundColor = when {
                                cell.filled -> cell.fillColor ?: Color.LightGray
                                cell.selected -> Color(0xFFE3F2FD)
                                else -> Color.White
                            }
                            
                            val borderColor = if (cell.selected) Color(0xFF1976D2) else Color(0xFFCCCCCC)
                            
                            Box(
                                modifier = Modifier
                                    .size(cellSize)
                                    .background(backgroundColor)
                                    .border(1.dp, borderColor),
                                contentAlignment = Alignment.Center
                            ) {
                                if (cell.number != null) {
                                    Text(
                                        text = cell.number.toString(),
                                        fontSize = 10.sp,
                                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                                        color = cell.numberColor ?: Color.Black,
                                    )
                                }
                            }
                        }
                    }
                }
            }
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(text = "提示") },
            text = { Text(text = dialogMessage) },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text(text = "确定")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RectangleFillGamePreview() {
    RectangleFillInterfaceTheme {
        RectangleFillGame()
    }
}