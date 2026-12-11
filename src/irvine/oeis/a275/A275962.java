package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275962 Total number of nonzero digits that occur on the multiply occupied slopes of the factorial base representation of n: a(n) = A275812(A275734(n)). (See comments for more exact definition).
 * @author Gregory Morse
 */
public class A275962 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275962() {
    super(0, DirectSequence.create(new A275812()), new A275734());
  }
}
