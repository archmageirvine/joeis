package irvine.oeis.a336;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a000.A000027;

/**
 * A336497 Numbers that cannot be written as a product of superfactorials A000178.
 * @author Gregory Morse
 */
public class A336497 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A336497() {
    super(new A000027(), new A336496());
  }
}
