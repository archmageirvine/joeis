package irvine.oeis.a095;

import irvine.oeis.FilterNumberSequence;

/**
 * A095781 Values of n for which A095777(n) is 12 (those terms which are expressible in decimal digits for bases 2 through 13, but not for base 14).
 * through 13, but not for base 14).
 * @author Gregory Morse
 */
public class A095781 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A095781() {
    super(1, 10, k -> A095777.initialBases(k) == 12);
  }
}
