package irvine.oeis.a134;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A134525 Column 2 of triangle T=A134523, also equals column 0 of the matrix power T^6, where column k of T = column 0 of matrix power T^{(k+1)(k+2)/2} for k&gt;=0.
 * @author Gregory Morse
 */
public class A134525 extends TriangleSelector {

  /** Construct the sequence. */
  public A134525() {
    super(0, new A134523(), 0, n -> new int[] {n + 2, 2});
  }
}
