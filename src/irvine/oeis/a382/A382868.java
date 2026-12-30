package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A382868 a(1) = 1, a(2) = 2. For n &gt; 2 a(n) is the smallest novel number divisible by the smallest prime p which divides a(n-1) but does not divide a(n-2). If no such prime exists a(n) is the least novel k such that gcd(k, a(n-1)) &gt; 1.
 * @author Gregory Morse
 */
public class A382868 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A382868() {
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
    return d == 1 ? Functions.GCD.i(last, k) > 1 : k % Functions.LPF.i(d) == 0;
  }
}
