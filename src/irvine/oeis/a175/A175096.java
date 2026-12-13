package irvine.oeis.a175;

import irvine.math.z.BinaryRunType;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A175096 Write n in binary (without leading 0's). a(n) = the number of distinct numerical values made by permutating the runs of 0's and the runs of 1's, such that the runs (of nonzero length) of 1's alternate with the runs (of nonzero length) of 0's. The permutated binary numbers (those not equal to n) may start with leading 0's.
 * @author Gregory Morse
 */
public class A175096 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A175096() {
    super(1, new A000027(), n -> BinaryRunType.count(n).shiftLeft(n.isEven() ? 1 : 0));
  }
}
