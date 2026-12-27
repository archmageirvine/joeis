package irvine.oeis.a303;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.GreedyDivisorWalk;

/**
 * A303751 Suspected divisor-or-multiple permutation: a(1) = 1, and for n &gt; 1, a(n) is either the least divisor of a(n-1) not already present, or (if all divisors already used), a(n) = a(n-1) * {the least power of the least prime not dividing a(n-1) such that the term is not already present}.
 * @author Gregory Morse
 */
public class A303751 extends GreedyDivisorWalk {

  private final Fast mPrime = new Fast();

  /**
   * Construct the sequence.
   * @param unitary use unitary divisors
   */
  protected A303751(final boolean unitary) {
    super(unitary);
  }

  /** Construct the sequence. */
  public A303751() {
    this(false);
  }

  @Override
  protected Z select(final Z n) {
    final Z d = least(n);
    if (!d.isZero()) {
      return d;
    }
    long p = 2;
    while (n.mod(p) == 0) {
      p = mPrime.nextPrime(p);
    }
    Z t = n.multiply(p);
    while (used(t)) {
      t = t.multiply(p);
    }
    return t;
  }
}
