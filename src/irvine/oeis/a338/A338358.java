package irvine.oeis.a338;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a280.A280985;

/**
 * A338358 First differences of A280985.
 * @author Gregory Morse
 */
public class A338358 extends DifferenceSequence {

  /** Construct the sequence. */
  public A338358() {
    super(1, new A280985());
  }
}
