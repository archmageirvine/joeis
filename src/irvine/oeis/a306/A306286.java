package irvine.oeis.a306;

import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryIndexTransforms;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A306286 a(n) is the product of the positions of the ones in the binary expansion of n (the most significant bit having position 1).
 * @author Gregory Morse
 */
public class A306286 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A306286() {
    super(0, new A001477(), BinaryIndexTransforms::reverseProduct);
  }
}
