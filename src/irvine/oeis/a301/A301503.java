package irvine.oeis.a301;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A301503 Number of compositions (ordered partitions) of n into square parts (A000290) such that no two adjacent parts are equal (Carlitz compositions).
 * parts are equal (Carlitz compositions).
 * @author Gregory Morse
 */
public class A301503 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A301503() {
    super(0, Mode.LINEAR, PartSet.SQUARE);
  }
}
