package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A344855 Number T(n,k) of permutations of [n] having k cycles of the form (c1, c2, ..., c_m) where c1 = min_{i&gt;=1} c_i and c_j = min_{i&gt;=j} c_i or c_j = max_{i&gt;=j} c_i; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A344855 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A344855() {
    super(0, 1, n -> n, n -> 1,
      n -> Z.ONE.shiftLeft(Math.max(0, n - 2)), n -> Z.ONE.shiftLeft(Math.max(0, n - 2)));
  }
}
