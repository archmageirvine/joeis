package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A350927 a(1)=1, a(2)=2; for n &gt; 2, a(n) is the smallest unused positive number such that gcd(a(n-1) * |a(n-1) - a(n-2)|, a(n)) &gt; 1.
 * @author Gregory Morse
 */
public class A350927 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A350927() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.l((long) last * Math.abs(last - older), k) > 1;
  }
}
