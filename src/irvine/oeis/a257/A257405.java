package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A257405 For n=1 or prime, a(n)=n; otherwise, a(n) is the smallest number not already used which shares a factor with a(n-1).
 * @author Gregory Morse
 */
public class A257405 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A257405() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.PRIME.is(n) ? k == n : Functions.GCD.i(k, last) > 1;
  }
}
