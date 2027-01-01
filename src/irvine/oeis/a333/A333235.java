package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A333235 a(n) is the product of indices of unitary prime power divisors of n.
 * @author Gregory Morse
 */
public class A333235 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A333235() {
    super(1, (p, e) -> {
      final Z power = p.pow(e);
      Z count = Z.ZERO;
      for (int k = 1; k < power.bitLength(); ++k) {
        count = count.add(Functions.PRIME_PI.z(power.root(k)));
      }
      return count;
    });
  }
}
