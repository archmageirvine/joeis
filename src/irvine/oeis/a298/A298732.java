package irvine.oeis.a298;

import irvine.oeis.CarlitzCompositionSequence;

/**
 * A298732 Number of compositions (ordered partitions) of n into parts &gt; 1 such that no two adjacent parts are equal (Carlitz compositions).
 * @author Gregory Morse
 */
public class A298732 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A298732() {
    super(0, Mode.LINEAR, PartSet.ABOVE_ONE);
  }
}
