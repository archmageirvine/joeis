package irvine.oeis.a402;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;
import irvine.oeis.transform.RestrictedPrimeExponentSequence;

/**
 * A402674 Exponentially odd Achilles numbers.
 * @author Gregory Morse
 */
public class A402674 extends FilterSequence {

  /** Construct the sequence. */
  public A402674() {
    super(1, new RestrictedPrimeExponentSequence(1, new A005408().skip()), k -> !k.isOne() && !Predicates.POWER.is(k));
  }
}
