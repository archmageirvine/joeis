package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A379840 Numbers that are the sum + product of a unique multiset of positive integers &gt; 1.
 * @author Gregory Morse
 */
public class A379840 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A379840() {
    super(1, 1, new A379669().skip(1), Z.ONE);
  }
}
