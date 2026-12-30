package irvine.oeis.a086;

import irvine.math.set.IntegerPermutation;
import irvine.math.z.Z;

/**
 * A086590 Maximum cycle size in range [A014137(n-1)..A014138(n-1)] of permutations A072088/A072089.
 * @author Gregory Morse
 */
public class A086590 extends A086588 {

  @Override
  protected Z statistic(final int[] p) {
    return Z.valueOf(IntegerPermutation.toCycles(p).stream().mapToInt(c -> c.length).max().orElseThrow());
  }
}
