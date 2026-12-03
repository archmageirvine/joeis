package irvine.oeis.a080;

import irvine.oeis.DirectSequence;
import irvine.oeis.a014.A014486;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A080299 A014486-encoding of plane binary trees (Stanley's d) whose interior zigzag-tree (Stanley's c, i.e., tree obtained by discarding the outermost edges of the binary tree) is isomorphic to a valid plane binary tree (Stanley's d).
 * @author Gregory Morse
 */
public class A080299 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A080299() {
    super(0, DirectSequence.create(new A080310()), new A014486());
  }
}
