package irvine.oeis.a353;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A353353 Number of ways to write n as a product of the terms of A332820 larger than 1; a(1) = 1 by convention (an empty product).
 * @author Gregory Morse
 */
public class A353353 extends RestrictedFactorizationSequence {

  // The weights in A048675 alternate between 1 and -1 modulo 3.
  static int balance(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    int sum = 0;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      sum += Functions.PRIME_PI.z(p).isOdd() ? e : -e;
    }
    return sum;
  }

  /** Construct the sequence. */
  public A353353() {
    super(d -> balance(d) % 3 == 0, false);
  }
}
