package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A127202 a(1)=1, a(2)=2; a(n) = the smallest positive integer not occurring earlier in the sequence such that gcd(a(n), a(n-1)) does not equal gcd(a(n-1), a(n-2)).
 * @author Gregory Morse
 */
public class A127202 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A127202() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(last, k) != Functions.GCD.i(older, last);
  }
}
