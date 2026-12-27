package irvine.oeis.a256;

import irvine.oeis.DifferenceSequence;

/**
 * A256795 Difference sequence of A256793.
 * @author Gregory Morse
 */
public class A256795 extends DifferenceSequence {

  /** Construct the sequence. */
  public A256795() {
    super(1, new A256793());
  }
}
