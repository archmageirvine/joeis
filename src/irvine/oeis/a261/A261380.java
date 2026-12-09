package irvine.oeis.a261;

import irvine.oeis.PerimeterPatternGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A261380 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00001011 00010101 or 01010101.
 * 00001011 00010101 or 01010101.
 * @author Gregory Morse
 */
public class A261380 extends LambdaArray {

  /** Construct the sequence. */
  public A261380() {
    super(1, 1, 1, -1, new PerimeterPatternGrid("00001011", "00010101", "01010101")::rectangle);
  }
}
