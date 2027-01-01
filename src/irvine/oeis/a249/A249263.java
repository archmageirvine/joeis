package irvine.oeis.a249;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorSumFilter;

/**
 * A249263 Primitive, odd, squarefree abundant numbers.
 * @author Gregory Morse
 */
public class A249263 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A249263() {
    super(Type.UNITARY, 2);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    if (sum <= 2 * n || !Predicates.SQUARE_FREE.is(n)) {
      return false;
    }
    // Dropping the largest prime maximizes the remaining abundancy.
    final long p = Functions.GPF.l(n);
    return sum / (p + 1) < 2 * (n / p);
  }
}
