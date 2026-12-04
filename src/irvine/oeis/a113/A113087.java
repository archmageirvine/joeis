package irvine.oeis.a113;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A113087 Row sums of triangle A113084, which satisfies the recurrence: A113084(n,k) = [A113084^3](n-1,k-1) + [A113084^3](n-1,k).
 * [A113084^3](n-1,k).
 * @author Gregory Morse
 */
public class A113087 extends RowSumSequence {

  /** Construct the sequence. */
  public A113087() {
    super(new A113084());
  }
}
