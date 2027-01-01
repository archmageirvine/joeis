package irvine.oeis.a223;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A223138 Numbers n such that sigma(n+1) - sigma(n-1) = n / k for some integer, where sigma(n) = A000203 (sum of divisors of n).
 * @author Gregory Morse
 */
public class A223138 extends FilterSequence {

  /** Construct the sequence. */
  public A223138() {
    super(1, new A000027(), n -> {
      if (n.isOne()) {
        return false;
      }
      final Z diff = Functions.SIGMA1.z(n.add(1)).subtract(Functions.SIGMA1.z(n.subtract(1))).abs();
      return !diff.isZero() && n.mod(diff).isZero();
    });
  }
}
