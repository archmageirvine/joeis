package irvine.oeis.a225;

import irvine.oeis.DirectSequence;
import irvine.oeis.a071.A071253;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A225892 Numbers of the form p^2 * (p^2 + 1) where p is in A225856.
 * @author Gregory Morse
 */
public class A225892 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A225892() {
    super(1, DirectSequence.create(new A071253()), new A225856());
  }
}
