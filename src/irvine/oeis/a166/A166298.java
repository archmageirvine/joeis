package irvine.oeis.a166;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000111;

/**
 * A166298 Number of simsun permutations of {1,2,...,n} having at least one 321 pattern. A permutation p in S_n is said to be simsun if it has no double descents and with the hereditary property that when n, n-1, ..., 2, 1 are deleted in succession, the property of not having double descents is preserved after each deletion.
 * @author Gregory Morse
 */
public class A166298 extends A000111 {

  /** Construct the sequence. */
  public A166298() {
    super.next();
  }

  @Override
  public Z next() {
    final Z euler = super.next();
    return euler.subtract(Functions.CATALAN.z(mN - 1));
  }
}
