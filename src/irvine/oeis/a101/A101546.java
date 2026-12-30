package irvine.oeis.a101;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A101546 a(n) = A101544(A101544(n)).
 * @author Gregory Morse
 */
public class A101546 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A101546() {
    super(1, DirectSequence.create(1, new A101544()), new A101544());
  }
}
