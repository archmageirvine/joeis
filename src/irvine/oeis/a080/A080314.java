package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080314 Breadth-first-wise A063171-like-encoding of A080299-trees.
 * @author Gregory Morse
 */
public class A080314 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080314() {
    super(0, new A080313(), t -> new Z(t.toString(2)));
  }
}
