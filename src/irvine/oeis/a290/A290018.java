package irvine.oeis.a290;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a125.A125134;

/**
 * A290018 Numbers with exactly five Brazilian representations: bases 1 &lt; b_1 &lt; b_2 &lt; b_3 &lt; b_4 &lt; b_5 &lt; n-1 such that n is a repdigit in base b_i.
 * @author Gregory Morse
 */
public class A290018 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A290018() {
    super(1, n -> A125134.representations(n) == 5);
  }
}
