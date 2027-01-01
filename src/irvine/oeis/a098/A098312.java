package irvine.oeis.a098;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A098312 A098311(A098311(n)).
 * @author Gregory Morse
 */
public class A098312 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A098312() {
    super(1, DirectSequence.forceCreate(1, new A098311()), new A098311());
  }
}
