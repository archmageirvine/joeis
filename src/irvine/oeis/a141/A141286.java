package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141286 a(n) = the smallest positive multiple of n such that a(n) is divisible by A001222(a(n)), where A001222(m) is the sum of the exponents in the prime factorization of m.
 * @author Gregory Morse
 */
public class A141286 extends LambdaSequence {

  /** Construct the sequence. */
  public A141286() {
    super(1, n -> {
      Z m = Z.valueOf(n);
      while (m.isOne() || !m.mod(Functions.BIG_OMEGA.z(m)).isZero()) {
        m = m.add(n);
      }
      return m;
    });
  }
}
