package irvine.oeis.a326;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a287.A287877;

/**
 * A326737 Numbers which converge to 4 under repeated application of the powertrain map of A133500.
 * @author Gregory Morse
 */
public class A326737 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A326737() {
    super(1, 1, new A287877(), 4);
  }
}
