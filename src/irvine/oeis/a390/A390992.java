package irvine.oeis.a390;

import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryIndexTransforms;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A390992 Sum of first sums of the binary indices of n.
 * @author Gregory Morse
 */
public class A390992 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A390992() {
    super(0, new A001477(), BinaryIndexTransforms::adjacentSum);
  }
}
