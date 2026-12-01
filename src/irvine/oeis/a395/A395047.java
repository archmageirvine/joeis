package irvine.oeis.a395;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003415;
import irvine.oeis.a241.A241917;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A395047 a(n) = A241917(A003415(n)).
 * @author Gregory Morse
 */
public class A395047 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A395047() {
    super(2, DirectSequence.create(new A241917()), new A003415());
  }
}
