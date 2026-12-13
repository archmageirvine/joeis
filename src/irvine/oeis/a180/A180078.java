package irvine.oeis.a180;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A180078 A180076(A180076(n)).
 * @author Gregory Morse
 */
public class A180078 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A180078() {
    super(0, DirectSequence.create(new A180076()), new A180076());
  }
}
