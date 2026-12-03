package irvine.oeis.a303;

import irvine.oeis.DirectSequence;
import irvine.oeis.a052.A052331;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A303772 Inverse of A303771.
 * @author Gregory Morse
 */
public class A303772 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A303772() {
    super(1, DirectSequence.create(new A303768()), new A052331());
  }
}
