package irvine.oeis.a259;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A259944 Number of (n+2) X (n+2) 0..1 arrays with each 3 X 3 subblock having clockwise perimeter pattern 00000000 00000001 or 00000101.
 * 00000001 or 00000101.
 * @author Gregory Morse
 */
public class A259944 extends LambdaSequence {

  /** Construct the sequence. */
  public A259944() {
    super(1, new PerimeterPatternGrid("00000000", "00000001", "00000101")::square);
  }
}
