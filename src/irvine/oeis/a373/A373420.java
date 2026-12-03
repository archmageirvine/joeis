package irvine.oeis.a373;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A373420 Number of Carlitz compositions of n (see A003242) such that the first and last parts are equal.
 * @author Gregory Morse
 */
public class A373420 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A373420() {
    super(0, Mode.EQUAL_ENDS, PartSet.ALL);
  }
}
