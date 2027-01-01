package irvine.oeis.a351;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a099.A099302;

/**
 * A351095 Semiprimes that are not the arithmetic derivative (A003415) of any integer.
 * @author Gregory Morse
 */
public class A351095 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A351095() {
    super(1, 2, new A099302(), (k, v) -> v.isZero() && Predicates.SEMIPRIME.is(k));
  }
}
