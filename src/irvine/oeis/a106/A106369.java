package irvine.oeis.a106;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A106369 Number of circular compositions of n such that no two adjacent parts are equal.
 * @author Gregory Morse
 */
public class A106369 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A106369() {
    super(1, Mode.NECKLACE, PartSet.ALL);
  }
}
