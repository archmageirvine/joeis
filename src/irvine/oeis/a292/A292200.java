package irvine.oeis.a292;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A292200 Number of Sommerville symmetrical cyclic compositions (on symmetric necklaces) of n that are Carlitz (adjacent parts on the circle are distinct).
 * (adjacent parts on the circle are distinct).
 * @author Gregory Morse
 */
public class A292200 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A292200() {
    super(1, Mode.SYMMETRIC, PartSet.ALL);
  }
}
