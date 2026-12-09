package irvine.oeis.a098;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A098553 A098551(A098551(n)).
 * @author Gregory Morse
 */
public class A098553 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A098553() {
    super(1, DirectSequence.create(new A098551()), new A098551());
  }
}
