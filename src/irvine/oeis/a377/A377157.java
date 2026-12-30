package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A377157 a(n) = n for n &lt;= 3; for n &gt; 3, a(n) is the smallest unused positive number that is coprime to a(n-1) if a(n-1) is prime and coprime to a(n-2) if a(n-2) is prime, else a(n) shares a factor with a(n-1) and a(n-2) if both are composite.
 * @author Gregory Morse
 */
public class A377157 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A377157() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Predicates.PRIME.is(k) ? 1 : 0;
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    final boolean p = value(last) == 1;
    final boolean q = value(older) == 1;
    return p || q ? (!p || Functions.GCD.i(last, k) == 1) && (!q || Functions.GCD.i(older, k) == 1)
      : Functions.GCD.i(last, k) > 1 && Functions.GCD.i(older, k) > 1;
  }
}
