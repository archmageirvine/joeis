package irvine.oeis.a124;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorSumFilter;

/**
 * A124142 Abundant numbers k such that sigma(k) is a perfect power.
 * @author Gregory Morse
 */
public class A124142 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A124142() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && Predicates.POWER.is(sum);
  }
}
