package irvine.oeis.a374;

import irvine.oeis.IntervalCompositionSequence;

/**
 * A374726 Number of gap-free Carlitz compositions of n.
 * @author Gregory Morse
 */
public class A374726 extends IntervalCompositionSequence {

  /** Construct the sequence. */
  public A374726() {
    super(1, false, Mode.CARLITZ);
  }
}
