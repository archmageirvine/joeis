package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080319 Breadth-first-wise A063171-like-encoding of the branch-reduced binomial-mod-2 binary trees (A080294).
 * @author Gregory Morse
 */
public class A080319 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080319() {
    super(0, new A080318(), t -> new Z(t.toString(2)));
  }
}
