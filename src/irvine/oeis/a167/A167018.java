package irvine.oeis.a167;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A167018 Column 2 of triangle T=A167015: a(n) = T(n+2,2) = [T^(n+2)](n-1,0) for n&gt;0 with a(0)=1.
 * @author Gregory Morse
 */
public class A167018 extends TriangleSelector {

  /** Construct the sequence. */
  public A167018() {
    super(0, new A167015(), 0, n -> new int[] {n + 2, 2});
  }
}
