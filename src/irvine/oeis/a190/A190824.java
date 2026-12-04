package irvine.oeis.a190;

import irvine.oeis.ShortChordExclusionSequence;

/**
 * A190824 Number of permutations of 2 copies of 1..n introduced in order 1..n with no element equal to another within a distance of 3.
 * within a distance of 3.
 * @author Gregory Morse
 */
public class A190824 extends ShortChordExclusionSequence {

  /** Construct the sequence. */
  public A190824() {
    super(0, 4, false);
  }
}
