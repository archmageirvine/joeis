package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179830 The first central column of triangle A179757, i.e., A179763(1), A179763(8), A179763(17), A179763(28), ...
 * @author Gregory Morse
 */
public class A179830 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179830() {
    super(new A179757(), k -> k.testBit(k.bitLength() / 2 + 2) ? Z.ONE : Z.ZERO);
  }
}
