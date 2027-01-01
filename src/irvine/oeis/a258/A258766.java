package irvine.oeis.a258;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.a256.A256271;

/**
 * A258766 Fixed points in A256271.
 * @author Gregory Morse
 */
public class A258766 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A258766() {
    super(1, new A256271());
  }
}
