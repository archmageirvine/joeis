package irvine.oeis.a301;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A301428 Number of compositions (ordered partitions) of n into prime parts such that no two adjacent parts are equal (Carlitz compositions).
 * equal (Carlitz compositions).
 * @author Gregory Morse
 */
public class A301428 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A301428() {
    super(0, Mode.LINEAR, PartSet.PRIME);
  }
}
