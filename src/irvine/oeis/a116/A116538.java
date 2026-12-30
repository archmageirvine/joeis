package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A116538 a(1)=1, a(2)=2; a(n) is the smallest positive integer not occurring earlier in the sequence such that gcd(a(n-2), a(n-1)+a(n)) = 1.
 * @author Gregory Morse
 */
public class A116538 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A116538() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.l((long) last + k, older) == 1;
  }
}
