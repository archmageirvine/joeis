package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A259840 a(1)=1, a(2)=2; a(n+2) is the smallest number not occurring earlier such that gcd(a(n),a(n+1)) * gcd(a(n+1),a(n+2)) = a(n+1).
 * @author Gregory Morse
 */
public class A259840 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A259840() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (long) Functions.GCD.i(older, last) * Functions.GCD.i(k, last) == last;
  }
}
