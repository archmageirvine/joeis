package irvine.oeis.a218;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A218694 Carlitz compositions of n into odd parts.
 * @author Gregory Morse
 */
public class A218694 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A218694() {
    super(0, Mode.LINEAR, PartSet.ODD);
  }
}
