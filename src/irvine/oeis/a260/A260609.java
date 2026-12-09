package irvine.oeis.a260;

import irvine.oeis.PerimeterPatternGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A260609 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000101 00010001 or 00010101.
 * 00000101 00010001 or 00010101.
 * @author Gregory Morse
 */
public class A260609 extends LambdaArray {

  /** Construct the sequence. */
  public A260609() {
    super(1, 1, 1, -1, new PerimeterPatternGrid("00000101", "00010001", "00010101")::rectangle);
  }
}
