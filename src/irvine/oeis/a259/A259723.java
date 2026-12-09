package irvine.oeis.a259;

import irvine.oeis.PerimeterPatternGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A259723 T(n,k) = Number of (n+2) X (k+2) 0..1 arrays with each 3 X 3 subblock having clockwise perimeter pattern 00000001 or 00000011.
 * 00000001 or 00000011.
 * @author Gregory Morse
 */
public class A259723 extends LambdaArray {

  /** Construct the sequence. */
  public A259723() {
    super(1, 1, 1, -1, new PerimeterPatternGrid("00000001", "00000011")::rectangle);
  }
}
