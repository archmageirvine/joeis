package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113086 Column 1 of triangle A113084, which satisfies the recurrence: A113084(n,k) = [A113084^3](n-1,k-1) + [A113084^3](n-1,k).
 * [A113084^3](n-1,k).
 * @author Gregory Morse
 */
public class A113086 extends TriangleSelector {

  /** Construct the sequence. */
  public A113086() {
    super(1, new A113084(), 0, n -> new int[] {n, 1});
  }
}
