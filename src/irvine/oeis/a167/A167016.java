package irvine.oeis.a167;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A167016 Column 0 of triangle T=A167015: a(n) = T(n,0) = [T^n](n-1,0) for n&gt;0 with a(0)=1.
 * @author Gregory Morse
 */
public class A167016 extends TriangleSelector {

  /** Construct the sequence. */
  public A167016() {
    super(0, new A167015(), 0, n -> new int[] {n, 0});
  }
}
