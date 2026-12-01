package irvine.oeis.a097;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A097247 A097246(A097246(n)).
 * @author Gregory Morse
 */
public class A097247 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A097247() {
    super(1, DirectSequence.create(new A097246()), new A097246());
  }
}
