package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A320123 a(1) = 1, a(2) = 2, a(3) = 3, and for any n &gt; 3, a(n) = the smallest positive integer not yet in the sequence such that gcd(a(n-2), a(n-1)), gcd(a(n-1), a(n)) and gcd(a(n), a(n-2)) are all distinct.
 * @author Gregory Morse
 */
public class A320123 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A320123() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    if (n == 3) {
      return true;
    }
    final int d = Functions.GCD.i(older, last);
    final int e = Functions.GCD.i(last, k);
    final int f = Functions.GCD.i(older, k);
    return d != e && d != f && e != f;
  }
}
