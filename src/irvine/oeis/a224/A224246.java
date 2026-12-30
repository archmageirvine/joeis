package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A224246 The number of n-permutations that have a unique smallest cycle and this cycle contains the element 1.
 * @author Gregory Morse
 */
public class A224246 extends A224245 {

  @Override
  protected Z choices(final int n, final int k) {
    return Functions.FALLING_FACTORIAL.z(n - 1, k - 1);
  }
}
