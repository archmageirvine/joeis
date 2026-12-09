package irvine.oeis.a260;

import irvine.oeis.PerimeterPatternGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A260138 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00010101 01010101 or 01010111.
 * 00010101 01010101 or 01010111.
 * @author Gregory Morse
 */
public class A260138 extends LambdaArray {

  /** Construct the sequence. */
  public A260138() {
    super(1, 1, 1, -1, new PerimeterPatternGrid("00010101", "01010101", "01010111")::rectangle);
  }
}
