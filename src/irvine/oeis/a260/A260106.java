package irvine.oeis.a260;

import irvine.oeis.PerimeterPatternGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A260106 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000101 or 00010101.
 * 00000001 00000101 or 00010101.
 * @author Gregory Morse
 */
public class A260106 extends LambdaArray {

  /** Construct the sequence. */
  public A260106() {
    super(1, 1, 1, -1, new PerimeterPatternGrid("00000001", "00000101", "00010101")::rectangle);
  }
}
