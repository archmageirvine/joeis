package irvine.oeis.a276;

import irvine.oeis.DirectSequence;
import irvine.oeis.a034.A034968;
import irvine.oeis.a225.A225901;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A276146 a(n) = A034968(A225901(n)).
 * @author Gregory Morse
 */
public class A276146 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A276146() {
    super(0, DirectSequence.create(new A034968()), new A225901());
  }
}
