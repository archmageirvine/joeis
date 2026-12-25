package irvine.oeis.a187;

import irvine.math.z.Z;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A187244 Triangle read by rows: T(n,k) is the number of permutations of [n] having k cycles with 2 alternating runs (it is assumed that the smallest element of the cycle is in the first position), 0&lt;=k&lt;=floor(n/3).
 * @author Gregory Morse
 */
public class A187244 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A187244() {
    super(0, n -> n / 3, n -> n < 3 ? Z.ZERO : Z.ONE.shiftLeft(n - 2).subtract(1));
  }
}
