package irvine.oeis.a288;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a125.A125134;

/**
 * A288783 Brazilian numbers which have only one Brazilian representation.
 * @author Gregory Morse
 */
public class A288783 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A288783() {
    super(1, n -> A125134.representations(n) == 1);
  }
}
