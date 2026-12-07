package irvine.oeis.a301;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A301500 Number of compositions (ordered partitions) of n into squarefree parts (A005117) such that no two adjacent parts are equal (Carlitz compositions).
 * adjacent parts are equal (Carlitz compositions).
 * @author Gregory Morse
 */
public class A301500 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A301500() {
    super(0, Mode.LINEAR, PartSet.SQUAREFREE);
  }
}
