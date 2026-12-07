package irvine.oeis.a326;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a287.A287877;

/**
 * A326738 Numbers which converge to 5 under repeated application of the powertrain map of A133500.
 * @author Gregory Morse
 */
public class A326738 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A326738() {
    super(1, 1, new A287877(), 5);
  }
}
