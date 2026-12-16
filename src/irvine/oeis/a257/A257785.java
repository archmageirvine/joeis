package irvine.oeis.a257;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.BelgianNumbers;

/**
 * A257785 Numbers that are Belgian-k for exactly one k.
 * @author Gregory Morse
 */
public class A257785 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A257785() {
    super(1, 0, n -> Integer.bitCount(BelgianNumbers.starts(n)) == 1);
  }
}
