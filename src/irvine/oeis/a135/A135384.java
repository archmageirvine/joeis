package irvine.oeis.a135;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a287.A287877;

/**
 * A135384 Numbers which converge to 2592 under repeated application of the powertrain map of A133500.
 * @author Gregory Morse
 */
public class A135384 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A135384() {
    super(1, 1, new A287877(), 2592);
  }
}
