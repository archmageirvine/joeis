package irvine.oeis.a285;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A285994 Number of increasing runs in all Carlitz compositions of n.
 * @author Gregory Morse
 */
public class A285994 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A285994() {
    super(0, Mode.INCREASING_RUNS, PartSet.ALL);
  }
}
