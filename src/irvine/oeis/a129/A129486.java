package irvine.oeis.a129;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorSumFilter;

/**
 * A129486 Odd unitary abundant numbers that are not odd, squarefree, ordinary abundant numbers.
 * @author Gregory Morse
 */
public class A129486 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A129486() {
    super(Type.UNITARY, 2);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && !Predicates.SQUARE_FREE.is(n);
  }
}
