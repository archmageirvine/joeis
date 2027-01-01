package irvine.oeis.a256;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a254.A254077;

/**
 * A256213 Indices of prime terms in A254077.
 * @author Gregory Morse
 */
public class A256213 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256213() {
    super(1, 1, new A254077(), v -> v.isProbablePrime());
  }
}
