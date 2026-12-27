package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080269 Breadth-first-wise A063171-like-encoding of the stunted binomial-mod-2 zigzag trees (A080264).
 * @author Gregory Morse
 */
public class A080269 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080269() {
    super(0, new A080268(), t -> new Z(t.toString(2)));
  }
}
