package irvine.oeis.a136;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A136164 a(n) is the number of divisors of n that are each coprime to the previous or the following divisor of n.
 * @author Gregory Morse
 */
public class A136164 extends Sequence1 {

  private long mN;
  private final boolean mPairs;

  protected A136164(final boolean pairs) {
    mPairs = pairs;
  }

  /** Construct the sequence. */
  public A136164() {
    this(false);
  }

  @Override
  public Z next() {
    final Z[] d = Jaguar.factor(++mN).divisorsSorted();
    int count = 0;
    boolean previous = false;
    for (int k = 1; k < d.length; ++k) {
      final boolean coprime = Z.ONE.equals(d[k - 1].gcd(d[k]));
      if (coprime) {
        count += mPairs || previous ? 1 : 2;
      }
      previous = coprime;
    }
    return Z.valueOf(count);
  }
}
