package irvine.oeis.a276;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A276440 a(n) = greatest ludic number (A003309) that divides n.
 * @author Gregory Morse
 */
public class A276440 extends LambdaSequence {

  /** Construct the sequence. */
  public A276440() {
    this(new LudicSieve());
  }

  private A276440(final LudicSieve sieve) {
    super(1, n -> {
      Z max = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.compareTo(max) > 0 && sieve.position(d)[1].isOne()) {
          max = d;
        }
      }
      return max;
    });
  }
}
