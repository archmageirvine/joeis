package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A349493 a(1)=1, a(2)=2; for n &gt; 2, a(n) is the smallest unused positive number such that gcd(a(n-2)+a(n-1), a(n)) &gt; 1 while gcd(a(n-2), a(n)) = 1 and gcd(a(n-1), a(n)) = 1.
 * @author Gregory Morse
 */
public class A349493 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A349493() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.l((long) older + last, k) > 1 && Functions.GCD.l((long) older * last, k) == 1;
  }
}
