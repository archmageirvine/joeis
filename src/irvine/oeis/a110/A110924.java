package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A110924 a(1) = 1, a(2) = 2; a(n) is smallest positive integer not among earlier terms of the sequence such that gcd(a(n), a(n-1) + a(n-2)) = 1.
 * @author Gregory Morse
 */
public class A110924 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A110924() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.l((long) last + older, k) == 1;
  }
}
