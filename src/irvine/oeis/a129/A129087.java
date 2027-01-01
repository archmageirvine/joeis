package irvine.oeis.a129;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorSumFilter;

/**
 * A129087 Odd doubly abundant numbers (A125639).
 * @author Gregory Morse
 */
public class A129087 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A129087() {
    super(Type.ORDINARY, 2);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && Predicates.ABUNDANT.is(sum - n);
  }
}
