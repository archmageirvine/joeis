package irvine.oeis.a220;

import irvine.oeis.FilterSequence;

/**
 * A220627 Prime numbers that are not Brazilian.
 * @author Gregory Morse
 */
public class A220627 extends FilterSequence {

  /** Construct the sequence. */
  public A220627() {
    super(1, new A220570(), PRIME);
  }
}
