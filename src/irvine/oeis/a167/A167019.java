package irvine.oeis.a167;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A167019 Column 3 of triangle T=A167015: a(n) = T(n+3,3) = [T^(n+3)](n-1,0) for n&gt;0 with a(0)=1.
 * @author Gregory Morse
 */
public class A167019 extends TriangleSelector {

  /** Construct the sequence. */
  public A167019() {
    super(0, new A167015(), 0, n -> new int[] {n + 3, 3});
  }
}
