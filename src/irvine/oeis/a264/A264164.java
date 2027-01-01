package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003586;

/**
 * A264164 3-smooth numbers whose number of divisors is not 3-smooth.
 * @author Gregory Morse
 */
public class A264164 extends FilterSequence {

  protected A264164(final boolean smooth) {
    super(1, new A003586(), n -> smooth == (Predicates.SMOOTH.is(3, n.getLowestSetBit() + 1)
      && Predicates.SMOOTH.is(3, Functions.VALUATION.l(n, 3) + 1)));
  }

  /** Construct the sequence. */
  public A264164() {
    this(false);
  }
}
