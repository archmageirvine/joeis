package irvine.oeis.a186;

import irvine.math.z.Z;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A186764 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} having k increasing even cycles (0&lt;=k&lt;=n). A cycle (b(1), b(2), ...) is said to be increasing if, when written with its smallest element in the first position, it satisfies b(1)&lt;b(2)&lt;b(3)&lt;... .  A cycle is said to be even if it has an even number of entries. For example, the permutation (18)(2347)(569) has 2 increasing even cycles.
 * @author Gregory Morse
 */
public class A186764 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A186764() {
    super(0, n -> n / 2, n -> (n & 1) == 0 ? Z.ONE : Z.ZERO);
  }
}
