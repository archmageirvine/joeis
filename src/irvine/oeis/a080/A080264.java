package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080264 A063171-encoding of the stunted binomial-mod-2 zigzag trees. See A080263.
 * @author Gregory Morse
 */
public class A080264 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080264() {
    super(0, new A080263(), t -> new Z(t.toString(2)));
  }
}
