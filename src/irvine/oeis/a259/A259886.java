package irvine.oeis.a259;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A259886 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000000 00000001 or 00000011.
 * 00000001 or 00000011.
 * @author Gregory Morse
 */
public class A259886 extends LambdaSequence {

  /** Construct the sequence. */
  public A259886() {
    super(1, new PerimeterPatternGrid("00000000", "00000001", "00000011")::square);
  }
}
