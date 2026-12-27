package irvine.oeis.a290;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a125.A125134;

/**
 * A290017 Brazilian numbers which have exactly four Brazilian representations.
 * @author Gregory Morse
 */
public class A290017 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A290017() {
    super(1, n -> A125134.representations(n) == 4);
  }
}
