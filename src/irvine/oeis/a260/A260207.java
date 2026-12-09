package irvine.oeis.a260;

import irvine.oeis.PerimeterPatternGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A260207 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000000 00000001 or 00010001.
 * 00000000 00000001 or 00010001.
 * @author Gregory Morse
 */
public class A260207 extends LambdaArray {

  /** Construct the sequence. */
  public A260207() {
    super(1, 1, 1, -1, new PerimeterPatternGrid("00000000", "00000001", "00010001")::rectangle);
  }
}
