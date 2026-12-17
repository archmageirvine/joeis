package irvine.oeis.a167;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FiniteSequence;

/**
 * A167526 Prime factors of the speed of light in a vacuum, c = 299792458 (m/s).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A167526 extends FiniteSequence {

  /** Construct the sequence. */
  public A167526() {
    super(1, FINITE, Jaguar.factor(299792458).toZArray());
  }
}
