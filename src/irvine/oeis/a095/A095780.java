package irvine.oeis.a095;

import irvine.oeis.FilterNumberSequence;

/**
 * A095780 Values of n for which A095777(n) is 11 (those terms which are expressible in decimal digits for bases 2 through 12, but not for base 13).
 * through 12, but not for base 13).
 * @author Gregory Morse
 */
public class A095780 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A095780() {
    super(1, 10, k -> A095777.initialBases(k) == 11);
  }
}
