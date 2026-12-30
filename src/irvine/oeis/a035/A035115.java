package irvine.oeis.a035;

import irvine.oeis.a061.A061494;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A035115 Relative class number h- of cyclotomic field Q(zeta_m) where m is n-th term of A035113.
 * @author Gregory Morse
 */
public class A035115 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A035115() {
    super(1, new A035113(), m -> A061494.relativeClassNumber(m.intValueExact()));
  }
}
