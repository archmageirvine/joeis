package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A187250 Triangle read by rows: T(n,k) is the number of permutations of [n] having k cycles with at least 3 alternating runs (it is assumed that the smallest element of a cycle is in the first position), 0&lt;=k&lt;=floor(n/4).
 * @author Gregory Morse
 */
public class A187250 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A187250() {
    super(0, n -> n / 4, n -> Functions.FACTORIAL.z(n - 1).subtract(Z.ONE.shiftLeft(Math.max(0, n - 2))));
  }
}
