package irvine.oeis.a383;

import irvine.oeis.gf.ImplicitIntegerSeries;

/**
 * A383771 Number of noncrossing permutations of [n] avoiding 213 (and by symmetry 132, 231, or 312).
 * @author Sean A. Irvine
 */
public class A383771 extends ImplicitIntegerSeries {

  /** Construct the sequence. */
  public A383771() {
    // Substitute A(x) = 1 + u(x) in the defining equation.
    super(new long[][] {{0, -1}, {1, -4, 1}, {0, -4, 3}, {0, -1, 3}, {0, 0, 1}}, 1);
  }
}
