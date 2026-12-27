package irvine.oeis.a258;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a231.A231718;

/**
 * A258008 First differences of A231718.
 * @author Gregory Morse
 */
public class A258008 extends DifferenceSequence {

  /** Construct the sequence. */
  public A258008() {
    super(1, new A231718());
  }
}
