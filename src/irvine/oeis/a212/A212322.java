package irvine.oeis.a212;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A212322 Number of compositions of n such that no two adjacent parts are equal, and the first part is not equal to the last part if there is more than one part.
 * the last part if there is more than one part.
 * @author Gregory Morse
 */
public class A212322 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A212322() {
    super(0, Mode.CLOSED, PartSet.ALL);
  }
}
