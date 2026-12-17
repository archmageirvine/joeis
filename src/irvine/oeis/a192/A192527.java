package irvine.oeis.a192;

import irvine.oeis.DifferenceSequence;

/**
 * A192527 Difference sequence of A192476.
 * @author Gregory Morse
 */
public class A192527 extends DifferenceSequence {

  /** Construct the sequence. */
  public A192527() {
    super(1, new A192476());
  }
}
