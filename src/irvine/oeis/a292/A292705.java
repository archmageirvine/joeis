package irvine.oeis.a292;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorSumFilter;

/**
 * A292705 Nonsquarefree unitary abundant numbers.
 * @author Gregory Morse
 */
public class A292705 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A292705() {
    super(Type.UNITARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && !Predicates.SQUARE_FREE.is(n);
  }
}
