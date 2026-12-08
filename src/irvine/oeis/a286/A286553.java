package irvine.oeis.a286;

import irvine.factor.util.FactorUtils;
import irvine.oeis.a252.A252753;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A286553 a(n) = A046523(A252753(n)).
 * @author Gregory Morse
 */
public class A286553 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A286553() {
    super(0, new A252753(), FactorUtils::leastPrimeSignature);
  }
}
