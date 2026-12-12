package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.a122.A122245;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179775 The fourth central column of triangle A122245, i.e., A179762(4), A179762(11), A179762(20), A179762(31), ...
 * @author Gregory Morse
 */
public class A179775 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179775() {
    super(new A122245(), k -> k.testBit(k.bitLength() / 2 - 1) ? Z.ONE : Z.ZERO);
  }
}
