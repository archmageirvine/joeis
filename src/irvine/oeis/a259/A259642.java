package irvine.oeis.a259;

import irvine.oeis.PerimeterPatternGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A259642 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000000 or 00000001.
 * 00000000 or 00000001.
 * @author Gregory Morse
 */
public class A259642 extends LambdaArray {

  /** Construct the sequence. */
  public A259642() {
    super(1, 1, 1, -1, new PerimeterPatternGrid("00000000", "00000001")::rectangle);
  }
}
