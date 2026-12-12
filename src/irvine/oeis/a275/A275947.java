package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a056.A056170;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275947 Number of distinct slopes with multiple nonzero digits in factorial base representation of n: a(n) = A056170(A275734(n)). (See comments for more exact definition).
 * @author Gregory Morse
 */
public class A275947 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275947() {
    super(0, DirectSequence.create(new A056170()), new A275734());
  }
}
