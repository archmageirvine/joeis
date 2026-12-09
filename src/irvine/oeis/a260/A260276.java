package irvine.oeis.a260;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A260276 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000000 00000001 or 00001011.
 * 00000001 or 00001011.
 * @author Gregory Morse
 */
public class A260276 extends LambdaSequence {

  /** Construct the sequence. */
  public A260276() {
    super(1, new PerimeterPatternGrid("00000000", "00000001", "00001011")::square);
  }
}
