package irvine.oeis.a271;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A271419 If n is a ludic number, a(n)=0; if n is not a ludic number, a(n) is the ludic number that rejects n from the ludic number sieve.
 * the ludic number sieve.
 * @author Gregory Morse
 */
public class A271419 extends LambdaSequence {

  /** Construct the sequence. */
  public A271419() {
    this(new LudicSieve());
  }

  private A271419(final LudicSieve sieve) {
    super(1, n -> {
      final Z[] rc = sieve.position(Z.valueOf(n));
      return rc[1].isOne() ? Z.ZERO : sieve.pivot(rc[0].intValueExact());
    });
  }
}
