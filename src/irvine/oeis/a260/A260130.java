package irvine.oeis.a260;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A260130 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00010101 01010101 or 01010111.
 * 01010101 or 01010111.
 * @author Gregory Morse
 */
public class A260130 extends LambdaSequence {

  /** Construct the sequence. */
  public A260130() {
    super(1, new PerimeterPatternGrid("00010101", "01010101", "01010111")::square);
  }
}
