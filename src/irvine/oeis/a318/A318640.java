package irvine.oeis.a318;

import irvine.oeis.gf.ImplicitIntegerSeries;

/**
 * A318640 G.f. A(x) satisfies: Sum_{n&gt;=0} n * (x + (-1)^n*A(x))^n = 0.
 * @author Gregory Morse
 */
public class A318640 extends ImplicitIntegerSeries {

  /** Construct the sequence. */
  public A318640() {
    // With y=x+A, z=x-A the even and odd sums give
    // 2*y^2*(1-z^2)^2 + z*(1+z^2)*(1-y^2)^2 = 0.
    super(new long[][] {
      {0, 1, 2, -1, -4, -1, 2, 1}, {-1, 4, -5, 0, 5, -4, 1},
      {2, 5, 8, 6, -2, -3}, {1, 0, -6, 8, -3}, {-4, -5, -2, 3},
      {1, -4, 3}, {2, -1}, {-1}
    });
    setOffset(1);
  }
}
