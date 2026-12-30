package irvine.oeis.a381;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A381902 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number such that a(n) shares a factor with a(n-1), while the total number of prime factors, counted with multiplicity, of the form 4*k+1 and 4*k+3 for all terms a(1)..a(n) never differs by more than 1.
 * @author Gregory Morse
 */
public class A381902 extends GreedyAdjacentSequence {

  private final boolean mShared;
  private long mBalance = 0;

  protected A381902(final boolean shared) {
    super(2);
    mShared = shared;
  }

  protected boolean allowed(final long balance) {
    return Math.abs(balance) <= 1;
  }

  /** Construct the sequence. */
  public A381902() {
    this(true);
  }

  @Override
  protected int statistic(final int k) {
    final FactorSequence fs = Jaguar.factor(k);
    int balance = 0;
    for (final Z p : fs.toZArray()) {
      if (p.isOdd()) {
        balance += p.mod(4) == 1 ? fs.getExponent(p) : -fs.getExponent(p);
      }
    }
    return balance;
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    if ((Functions.GCD.i(last, k) > 1) != mShared || !allowed(mBalance + value(k))) {
      return false;
    }
    mBalance += value(k);
    return true;
  }
}
