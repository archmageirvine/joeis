package irvine.oeis.a207;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a206.A206818;

/**
 * A207385 A206818(n+1)-A206818(n).
 * @author Gregory Morse
 */
public class A207385 extends DifferenceSequence {

  /** Construct the sequence. */
  public A207385() {
    super(1, new A206818());
  }
}
