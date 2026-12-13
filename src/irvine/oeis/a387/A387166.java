package irvine.oeis.a387;

import java.util.TreeSet;
import java.util.function.BiPredicate;
import java.util.function.Consumer;

import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.EulerSquareFormSequence;
import irvine.oeis.a003.A003961;

/**
 * A387166 Numbers k for which gcd(k, A003961(k)) = gcd(sigma(k), A003961(k)) &gt; 1, and that satisfy Euler's condition for odd perfect numbers (A228058).
 * @author Gregory Morse
 */
public class A387166 extends EulerSquareFormSequence {

  private final Fast mPrimes = new Fast();
  private final A003961 mShift = new A003961();

  /** Construct the sequence. */
  public A387166() {
    super(0, false);
  }

  @Override
  protected void primes(final Z r, final FactorSequence fs, final Z limit, final Consumer<Z> action) {
    final TreeSet<Z> neighbors = new TreeSet<>();
    for (final Z q : fs.toZArray()) {
      final Z next = mPrimes.nextPrime(q);
      if (r.mod(next).isZero()) {
        super.primes(r, fs, limit, action);
        return;
      }
      neighbors.add(next);
      neighbors.add(mPrimes.prevPrime(q));
    }
    // A nonunit gcd requires two consecutive primes dividing n.
    // If the root does not supply both, the special prime is a neighbor.
    for (final Z p : neighbors) {
      if (p.compareTo(Z.FIVE) >= 0 && p.compareTo(limit) <= 0) {
        action.accept(p);
      }
    }
  }

  @Override
  protected BiPredicate<Z, Z> select(final Z square) {
    final Z shiftedSquare = mShift.a(square);
    final Z sigmaSquare = Functions.SIGMA1.z(square);
    return (p, power) -> {
      final Z shifted = shiftedSquare.multiply(mPrimes.nextPrime(p).pow(Functions.VALUATION.i(power, p)));
      final Z gcd = square.multiply(power).gcd(shifted);
      return !gcd.isOne() && gcd.equals(sigmaSquare.multiply(power.multiply(p).subtract(1).divide(p.subtract(1))).gcd(shifted));
    };
  }
}
