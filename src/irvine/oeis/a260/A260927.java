package irvine.oeis.a260;

import irvine.oeis.PerimeterPatternGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A260927 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00010101 00101011 or 01010101.
 * 00010101 00101011 or 01010101.
 * @author Gregory Morse
 */
public class A260927 extends LambdaArray {

  /** Construct the sequence. */
  public A260927() {
    super(1, 1, 1, -1, new PerimeterPatternGrid("00010101", "00101011", "01010101")::rectangle);
  }
}
