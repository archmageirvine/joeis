package irvine.oeis.a098;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A098314 A098313(A098313(n)).
 * @author Gregory Morse
 */
public class A098314 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A098314() {
    super(1, DirectSequence.create(new A098313()), new A098313());
  }
}
