package irvine.oeis.a261;

import irvine.oeis.PerimeterPatternSlab;
import irvine.oeis.triangle.LambdaArray;

/**
 * A261553 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000101 or 00001011.
 * 00000001 00000101 or 00001011.
 * @author Gregory Morse
 */
public class A261553 extends LambdaArray {

  /** Construct the sequence. */
  public A261553() {
    super(1, 1, 1, -1, new PerimeterPatternSlab("00000001", "00000101", "00001011")::rectangle);
  }
}
