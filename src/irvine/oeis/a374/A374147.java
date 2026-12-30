package irvine.oeis.a374;

import irvine.oeis.IntervalCompositionSequence;

/**
 * A374147 Number of complete Carlitz compositions of n.
 * @author Gregory Morse
 */
public class A374147 extends IntervalCompositionSequence {

  /** Construct the sequence. */
  public A374147() {
    super(1, true, Mode.CARLITZ);
  }
}
