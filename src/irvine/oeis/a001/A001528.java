package irvine.oeis.a001;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000370;

/**
 * A001528 NPN-equivalence classes of switching functions of exactly n variables.
 * @author Gregory Morse
 */
public class A001528 extends DifferenceSequence {

  /** Construct the sequence. */
  public A001528() {
    super(0, new PrependSequence(-1, new A000370(), 0));
  }
}
