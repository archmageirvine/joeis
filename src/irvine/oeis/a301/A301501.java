package irvine.oeis.a301;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A301501 Number of compositions (ordered partitions) of n into prime power parts (A246655) such that no two adjacent parts are equal (Carlitz compositions).
 * adjacent parts are equal (Carlitz compositions).
 * @author Gregory Morse
 */
public class A301501 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A301501() {
    super(0, Mode.LINEAR, PartSet.PRIME_POWER);
  }
}
