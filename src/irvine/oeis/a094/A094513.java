package irvine.oeis.a094;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A094513 A094511(A094511(n)).
 * @author Gregory Morse
 */
public class A094513 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A094513() {
    super(1, DirectSequence.forceCreate(1, new A094511()), new A094511());
  }
}
