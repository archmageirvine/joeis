package irvine.oeis.a134;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A134526 Column 3 of triangle T=A134523, also equals column 0 of the matrix power T^10, where column k of T = column 0 of matrix power T^{(k+1)(k+2)/2} for k&gt;=0.
 * @author Gregory Morse
 */
public class A134526 extends TriangleSelector {

  /** Construct the sequence. */
  public A134526() {
    super(0, new A134523(), 0, n -> new int[] {n + 3, 3});
  }
}
