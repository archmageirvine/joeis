package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A349491 a(1)=1, a(2)=4; for n &gt; 2, a(n) is the smallest unused positive number such that gcd(a(n-1)*n,a(n)) &gt; 1, where a(n) != a(n-1) and a(n) !=  n.
 * @author Gregory Morse
 */
public class A349491 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A349491() {
    super(4);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return k != n && Functions.GCD.l((long) last * n, k) > 1;
  }
}
