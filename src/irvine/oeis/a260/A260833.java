package irvine.oeis.a260;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A260833 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000011 or 00010101.
 * 00000011 or 00010101.
 * @author Gregory Morse
 */
public class A260833 extends LambdaSequence {

  /** Construct the sequence. */
  public A260833() {
    super(1, new PerimeterPatternGrid("00000001", "00000011", "00010101")::square);
  }
}
