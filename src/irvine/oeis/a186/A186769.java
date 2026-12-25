package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A186769 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} having k nonincreasing even cycles (0&lt;=k&lt;=floor(n/4)). A cycle (b(1), b(2), ...) is said to be increasing if, when written with its smallest element in the first position, it satisfies b(1)&lt;b(2)&lt;b(3)&lt;... .  A cycle is said to be even if it has an even number of entries. For example, the permutation (1528)(347)(6) has 1 nonincreasing even cycles.
 * @author Gregory Morse
 */
public class A186769 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A186769() {
    super(0, n -> n / 4, n -> (n & 1) == 0 ? Functions.FACTORIAL.z(n - 1).subtract(1) : Z.ZERO);
  }
}
