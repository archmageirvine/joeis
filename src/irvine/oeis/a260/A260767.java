package irvine.oeis.a260;

import irvine.oeis.PerimeterPatternGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A260767 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000011 or 00010011.
 * 00000001 00000011 or 00010011.
 * @author Gregory Morse
 */
public class A260767 extends LambdaArray {

  /** Construct the sequence. */
  public A260767() {
    super(1, 1, 1, -1, new PerimeterPatternGrid("00000001", "00000011", "00010011")::rectangle);
  }
}
