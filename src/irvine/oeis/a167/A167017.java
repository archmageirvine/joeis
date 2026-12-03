package irvine.oeis.a167;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A167017 Column 1 of triangle T=A167015: a(n) = T(n+1,1) = [T^(n+1)](n-1,0) for n&gt;0 with a(0)=1.
 * @author Gregory Morse
 */
public class A167017 extends TriangleSelector {

  /** Construct the sequence. */
  public A167017() {
    super(0, new A167015(), 0, n -> new int[] {n + 1, 1});
  }
}
