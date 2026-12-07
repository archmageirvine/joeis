package irvine.oeis.a292;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A292906 Number of dihedral Carlitz compositions of n.
 * @author Gregory Morse
 */
public class A292906 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A292906() {
    super(1, Mode.DIHEDRAL, PartSet.ALL);
  }
}
