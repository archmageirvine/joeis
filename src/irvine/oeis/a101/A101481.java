package irvine.oeis.a101;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A101481 Column 0 of triangular matrix T=A101479, in which row n equals row (n-1) of T^(n-1) followed by '1'.
 * @author Gregory Morse
 */
public class A101481 extends TriangleSelector {

  /** Construct the sequence. */
  public A101481() {
    super(0, new A101479(), 0, n -> new int[] {n, 0});
  }
}
