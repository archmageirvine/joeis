package irvine.oeis.a290;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a125.A125134;

/**
 * A290016 Brazilian numbers which have exactly three Brazilian representations.
 * @author Gregory Morse
 */
public class A290016 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A290016() {
    super(1, n -> A125134.representations(n) == 3);
  }
}
