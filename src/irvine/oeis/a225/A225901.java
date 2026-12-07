package irvine.oeis.a225;

import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A225901 Write n in factorial base, then replace each nonzero digit d of radix k with k-d.
 * @author Gregory Morse
 */
public class A225901 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A225901() {
    super(0, new A001477(), n -> FactorialBaseDigits.complement(n));
  }
}
