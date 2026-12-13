package irvine.oeis.a157;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a156.A156799;

/**
 * A157334 First differences of A156799.
 * @author Gregory Morse
 */
public class A157334 extends DifferenceSequence {

  /** Construct the sequence. */
  public A157334() {
    super(1, new A156799());
  }
}
