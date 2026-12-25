package irvine.oeis.a384;

import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryIndexTransforms;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A384883 Number of maximal sparse subsets of the binary indices of n, where a set is sparse iff 1 is not a first difference.
 * @author Gregory Morse
 */
public class A384883 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A384883() {
    super(0, new A001477(), BinaryIndexTransforms::maximalSparse);
  }
}
