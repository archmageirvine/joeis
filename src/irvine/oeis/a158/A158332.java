package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A158332 Greater of twin primes, each prime having an even digit sum.
 * @author Gregory Morse
 */
public class A158332 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A158332() {
    super(1, 2, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    return p.add(2).equals(q) && Functions.DIGIT_SUM.z(p).isEven() && Functions.DIGIT_SUM.z(q).isEven();
  }
}
