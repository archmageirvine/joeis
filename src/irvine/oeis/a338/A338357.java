package irvine.oeis.a338;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a283.A283312;

/**
 * A338357 First differences of A283312.
 * @author Gregory Morse
 */
public class A338357 extends DifferenceSequence {

  /** Construct the sequence. */
  public A338357() {
    super(1, new A283312());
  }
}
