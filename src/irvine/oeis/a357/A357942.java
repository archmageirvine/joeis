package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A357942 a(1)=1, a(2)=2. Thereafter, if there are prime divisors p | a(n-1) that are coprime to a(n-2), a(n) is the least novel multiple of the product of these primes. Otherwise a(n) is the least novel multiple of the squarefree kernel of a(n-1). See comments.
 * @author Gregory Morse
 */
public class A357942 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A357942() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.RAD.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    final int r = value(last);
    final int d = r / Functions.GCD.i(r, older);
    return k % (d == 1 ? r : d) == 0;
  }
}
