package irvine.oeis.a395;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a392.A392178;

/**
 * A395351 First differences of A392178.
 * @author Gregory Morse
 */
public class A395351 extends DifferenceSequence {

  /** Construct the sequence. */
  public A395351() {
    super(0, new A392178());
  }
}
