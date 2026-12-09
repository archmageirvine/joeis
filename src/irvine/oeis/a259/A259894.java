package irvine.oeis.a259;

import irvine.oeis.PerimeterPatternGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A259894 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000000 00000001 or 00000011.
 * 00000000 00000001 or 00000011.
 * @author Gregory Morse
 */
public class A259894 extends LambdaArray {

  /** Construct the sequence. */
  public A259894() {
    super(1, 1, 1, -1, new PerimeterPatternGrid("00000000", "00000001", "00000011")::rectangle);
  }
}
