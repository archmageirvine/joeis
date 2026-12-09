package irvine.oeis.a261;

import irvine.oeis.PerimeterPatternSlab;
import irvine.oeis.triangle.LambdaArray;

/**
 * A261709 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000101 or 00000111.
 * 00000001 00000101 or 00000111.
 * @author Gregory Morse
 */
public class A261709 extends LambdaArray {

  /** Construct the sequence. */
  public A261709() {
    super(1, 1, 1, -1, new PerimeterPatternSlab("00000001", "00000101", "00000111")::rectangle);
  }
}
