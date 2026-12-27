package irvine.oeis.a226;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a182.A182402;

/**
 * A226029 First differences of A182402.
 * @author Gregory Morse
 */
public class A226029 extends DifferenceSequence {

  /** Construct the sequence. */
  public A226029() {
    super(1, new A182402());
  }
}
