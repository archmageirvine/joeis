package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A349472 a(1)=1; for n &gt; 1, a(n) is the smallest unused positive number such that gcd(a(n-1)+n,a(n)) &gt; 1.
 * @author Gregory Morse
 */
public class A349472 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A349472() {
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.l((long) last + n, k) > 1;
  }
}
