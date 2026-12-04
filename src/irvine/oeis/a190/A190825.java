package irvine.oeis.a190;

import irvine.oeis.ShortChordExclusionSequence;

/**
 * A190825 Number of permutations of 2 copies of 1..n introduced in order 1..n with no element equal to another within a distance of 4.
 * within a distance of 4.
 * @author Gregory Morse
 */
public class A190825 extends ShortChordExclusionSequence {

  /** Construct the sequence. */
  public A190825() {
    super(0, 5, false);
  }
}
