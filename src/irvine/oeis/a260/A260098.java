package irvine.oeis.a260;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A260098 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000101 or 00010101.
 * 00000101 or 00010101.
 * @author Gregory Morse
 */
public class A260098 extends LambdaSequence {

  /** Construct the sequence. */
  public A260098() {
    super(1, new PerimeterPatternGrid("00000001", "00000101", "00010101")::square);
  }
}
