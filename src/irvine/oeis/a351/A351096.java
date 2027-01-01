package irvine.oeis.a351;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a099.A099302;

/**
 * A351096 Semiprimes that are the arithmetic derivative (A003415) of some number.
 * @author Gregory Morse
 */
public class A351096 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A351096() {
    super(1, 2, new A099302(), (k, v) -> !v.isZero() && Predicates.SEMIPRIME.is(k));
  }
}
