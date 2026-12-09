package irvine.oeis.a260;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A260169 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000101 or 00010001.
 * 00000101 or 00010001.
 * @author Gregory Morse
 */
public class A260169 extends LambdaSequence {

  /** Construct the sequence. */
  public A260169() {
    super(1, new PerimeterPatternGrid("00000001", "00000101", "00010001")::square);
  }
}
