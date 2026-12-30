package irvine.oeis.a086;

import irvine.math.set.IntegerPermutation;
import irvine.math.z.Z;

/**
 * A086591 Least common multiple of cycle sizes in range [A014137(n-1)..A014138(n-1)] of permutations A072088/A072089.
 * @author Gregory Morse
 */
public class A086591 extends A086588 {

  @Override
  protected Z statistic(final int[] p) {
    return new IntegerPermutation(p).order();
  }
}
