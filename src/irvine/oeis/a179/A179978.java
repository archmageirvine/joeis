package irvine.oeis.a179;

import irvine.oeis.DirectSequence;
import irvine.oeis.a108.A108971;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A179978 A108971(A108971(n)).
 * @author Gregory Morse
 */
public class A179978 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A179978() {
    super(1, DirectSequence.forceCreate(1, new A108971()), new A108971());
  }
}
