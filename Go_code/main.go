package main

import (
	"fmt"
	"time"
)

func getTodayDate() string {
	today := time.Now()
	return today.Format("2006/01/02")
}

func main() {
	fmt.Println("Hello, I'm BOTAN!")
	today := getTodayDate()
	fmt.Println("今日の日付: ", today)
}
