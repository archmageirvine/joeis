package irvine.oeis.a102;

import irvine.oeis.DirectSequence;
import irvine.oeis.a100.A100806;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A102450 A100806(A100806(n)).
 * @author Gregory Morse
 */
public class A102450 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A102450() {
    super(1, DirectSequence.forceCreate(1, new A100806()), new A100806());
  }
}
