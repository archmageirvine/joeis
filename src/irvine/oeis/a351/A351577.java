package irvine.oeis.a351;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003557;
import irvine.oeis.a276.A276076;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A351577 a(n) = A003557(A276076(n)).
 * @author Gregory Morse
 */
public class A351577 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A351577() {
    super(0, DirectSequence.create(new A003557()), new A276076());
  }
}
