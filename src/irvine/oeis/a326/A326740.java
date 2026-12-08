package irvine.oeis.a326;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a287.A287877;

/**
 * A326740 Numbers which converge to 7 under repeated application of the powertrain map of A133500.
 * @author Gregory Morse
 */
public class A326740 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A326740() {
    super(1, 1, new A287877(), 7);
  }
}
