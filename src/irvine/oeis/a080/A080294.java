package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080294 A063171-encoding of the branch-reduced binomial-mod-2 binary trees.
 * @author Gregory Morse
 */
public class A080294 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080294() {
    super(0, new A080293(), t -> new Z(t.toString(2)));
  }
}
