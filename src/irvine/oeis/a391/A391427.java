package irvine.oeis.a391;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorSumFilter;

/**
 * A391427 Cubefree exponential abundant numbers: cubefree numbers k for which A051377(k) &gt; 2*k.
 * @author Gregory Morse
 */
public class A391427 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A391427() {
    super(Type.EXPONENTIAL, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && Predicates.CUBE_FREE.is(n);
  }
}
