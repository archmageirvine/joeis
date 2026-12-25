package irvine.oeis.a306;

import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryIndexTransforms;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A306754 The bottom entry in the difference table of the positions of the ones in the binary representation of n.
 * @author Gregory Morse
 */
public class A306754 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A306754() {
    super(0, new A001477(), BinaryIndexTransforms::bottomDifference);
  }
}
