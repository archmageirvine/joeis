package irvine.oeis.a220;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a125.A125134;

/**
 * A220570 Numbers that are not Brazilian numbers.
 * @author Gregory Morse
 */
public class A220570 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A220570() {
    super(1, n -> A125134.representations(n) == 0);
  }
}
