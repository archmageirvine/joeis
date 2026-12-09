package irvine.oeis.a112;

import irvine.oeis.DifferenceSequence;

/**
 * A112138 First differences of A112068.
 * @author Gregory Morse
 */
public class A112138 extends DifferenceSequence {

  /** Construct the sequence. */
  public A112138() {
    super(1, new A112068());
  }
}
