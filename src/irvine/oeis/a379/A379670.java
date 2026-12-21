package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A379670 Numbers that are not the sum + product of any multiset of positive integers &gt; 1. Zeros of A379669.
 * @author Gregory Morse
 */
public class A379670 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A379670() {
    super(1, 1, new A379669().skip(1), Z.ZERO);
  }
}
