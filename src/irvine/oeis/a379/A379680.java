package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A379680 Numbers that are not the sum + product of any set of positive integers &gt; 1. Zeros of A379679.
 * @author Gregory Morse
 */
public class A379680 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A379680() {
    super(1, 1, new A379679(), Z.ZERO);
  }
}
