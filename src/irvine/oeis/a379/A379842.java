package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A379842 Numbers that are the sum + product of a unique set of positive integers &gt; 1. Positions of 1 in A379679.
 * @author Gregory Morse
 */
public class A379842 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A379842() {
    super(1, 1, new A379679(), Z.ONE);
  }
}
