package irvine.oeis.a163;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a116.A116533;

/**
 * A163961 First differences of A116533.
 * @author Gregory Morse
 */
public class A163961 extends DifferenceSequence {

  /** Construct the sequence. */
  public A163961() {
    super(1, new A116533());
  }
}
