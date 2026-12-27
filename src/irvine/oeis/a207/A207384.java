package irvine.oeis.a207;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a206.A206815;

/**
 * A207384 A206815(n+1)-A206815(n).
 * @author Gregory Morse
 */
public class A207384 extends DifferenceSequence {

  /** Construct the sequence. */
  public A207384() {
    super(1, new A206815());
  }
}
