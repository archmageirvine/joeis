package irvine.oeis.a095;

import irvine.oeis.FilterNumberSequence;

/**
 * A095782 Values of n for which A095777(n) is 13 (those terms which are expressible in decimal digits for bases 2 through 14, but not for base 15).
 * through 14, but not for base 15).
 * @author Gregory Morse
 */
public class A095782 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A095782() {
    super(1, 10, k -> A095777.initialBases(k) == 13);
  }
}
