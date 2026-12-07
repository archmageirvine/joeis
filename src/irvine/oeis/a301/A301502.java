package irvine.oeis.a301;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A301502 Number of compositions (ordered partitions) of n into triangular parts (A000217) such that no two adjacent parts are equal (Carlitz compositions).
 * adjacent parts are equal (Carlitz compositions).
 * @author Gregory Morse
 */
public class A301502 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A301502() {
    super(0, Mode.LINEAR, PartSet.TRIANGULAR);
  }
}
