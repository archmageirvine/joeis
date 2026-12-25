package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A186766 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} having k nonincreasing odd cycles (0&lt;=k&lt;=floor(n/3)). A cycle (b(1), b(2), ...) is said to be increasing if, when written with its smallest element in the first position, it satisfies b(1)&lt;b(2)&lt;b(3)&lt;... .  A cycle is said to be odd if it has an odd number of entries. For example, the permutation (152)(347)(6)(8) has 1 nonincreasing odd cycle.
 * @author Gregory Morse
 */
public class A186766 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A186766() {
    super(0, n -> n / 3, n -> (n & 1) == 1 ? Functions.FACTORIAL.z(n - 1).subtract(1) : Z.ZERO);
  }
}
