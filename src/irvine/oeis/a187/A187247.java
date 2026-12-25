package irvine.oeis.a187;

import irvine.math.z.Z;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A187247 Triangle read by rows: T(n,k) is the number of permutations of [n] having k cycles with at most 2 alternating runs (it is assumed that the smallest element of the cycle is in the first position), 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A187247 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A187247() {
    super(0, n -> n, n -> Z.ONE.shiftLeft(Math.max(0, n - 2)));
  }
}
