package irvine.oeis.a086;

import irvine.math.set.IntegerPermutation;
import irvine.math.z.Z;

/**
 * A086589 Number of fixed points in range [A014137(n-1)..A014138(n-1)] of permutations A072088/A072089.
 * @author Gregory Morse
 */
public class A086589 extends A086588 {

  @Override
  protected Z statistic(final int[] p) {
    return Z.valueOf(IntegerPermutation.toCycles(p).stream().filter(c -> c.length == 1).count());
  }
}
