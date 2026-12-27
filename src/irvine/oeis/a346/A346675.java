package irvine.oeis.a346;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a088.A088176;

/**
 * A346675 First differences of A088176.
 * @author Gregory Morse
 */
public class A346675 extends DifferenceSequence {

  /** Construct the sequence. */
  public A346675() {
    super(1, new A088176());
  }
}
