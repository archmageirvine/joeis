package irvine.oeis.a275;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a265.A265906;

/**
 * A275953 First differences of A265906; second differences of A265905.
 * @author Gregory Morse
 */
public class A275953 extends DifferenceSequence {

  /** Construct the sequence. */
  public A275953() {
    super(1, new A265906());
  }
}
