package irvine.oeis.a386;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A386635 Triangle read by rows where T(n,k) is the number of separable type set partitions of {1..n} into k blocks.
 * @author Gregory Morse
 */
public class A386635 extends A386636 {

  @Override
  protected Z compute(final int n, final int k) {
    return Functions.STIRLING2.z(n, k).subtract(super.compute(n, k));
  }
}
