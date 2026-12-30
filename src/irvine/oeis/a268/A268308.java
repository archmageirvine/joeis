package irvine.oeis.a268;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A268308 a(1)=1, a(2)=2; thereafter a(n) is the smallest number not yet used such that a(n)+a(n-1)+a(n-2) is prime but a(n)+a(n-2) is not.
 * @author Gregory Morse
 */
public class A268308 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A268308() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.PRIME.is((long) k + last + older) && !Predicates.PRIME.is((long) k + older);
  }
}
