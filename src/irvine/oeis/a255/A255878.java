package irvine.oeis.a255;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a256.A256188;

/**
 * A255878 First differences of A256188.
 * @author Gregory Morse
 */
public class A255878 extends DifferenceSequence {

  /** Construct the sequence. */
  public A255878() {
    super(1, new A256188());
  }
}
