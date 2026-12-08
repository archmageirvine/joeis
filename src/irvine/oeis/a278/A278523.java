package irvine.oeis.a278;

import irvine.factor.util.FactorUtils;
import irvine.oeis.a249.A249818;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A278523 a(n) = A046523(A249818(n)).
 * @author Gregory Morse
 */
public class A278523 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A278523() {
    super(new A249818(), FactorUtils::leastPrimeSignature);
  }
}
