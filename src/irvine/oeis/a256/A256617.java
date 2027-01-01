package irvine.oeis.a256;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.TreeSet;

/**
 * A256617 Numbers having exactly two distinct prime factors, which are also adjacent prime numbers.
 * @author Gregory Morse
 */
public class A256617 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private final boolean mExtend;

  protected A256617(final boolean extend) {
    mExtend = extend;
    mPending.add(Z.SIX);
  }

  /** Construct the sequence. */
  public A256617() {
    this(false);
  }

  @Override
  public Z next() {
    final Z n = mPending.pollFirst();
    final Z[] primes = Jaguar.factor(n).toZArray();
    Z radical = Z.ONE;
    for (final Z p : primes) {
      radical = radical.multiply(p);
      mPending.add(n.multiply(p));
    }
    // Only squarefree products need to start a new interval of consecutive primes.
    if (radical.equals(n)) {
      final Z last = primes[primes.length - 1];
      final Z next = Functions.NEXT_PRIME.z(last);
      if (primes.length == 2) {
        mPending.add(last.multiply(next));
      }
      if (mExtend) {
        mPending.add(n.multiply(next));
      }
    }
    return n;
  }
}
