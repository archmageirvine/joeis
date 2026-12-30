package irvine.oeis.a392;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A392505 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused number such that a(n) shares a factor with a(n-1) while rad(a(n)*a(n-1)) has not previously occurred as the rad value of the product of adjacent terms, where rad = A007947.
 * @author Gregory Morse
 */
public class A392505 extends GreedyAdjacentSequence {

  private final Set<Long> mSeen = new HashSet<>(Set.of(2L));

  /** Construct the sequence. */
  public A392505() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.RAD.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    if (Functions.GCD.i(last, k) == 1) {
      return false;
    }
    return mSeen.add(Functions.LCM.l(value(last), value(k)));
  }
}
