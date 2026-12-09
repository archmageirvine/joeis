package irvine.oeis.a095;

import irvine.oeis.FilterNumberSequence;

/**
 * A095778 Values of n for which A095777(n) is 9 (those terms which are expressible in decimal digits for bases 2 through 10, but not for base 11).
 * through 10, but not for base 11).
 * @author Gregory Morse
 */
public class A095778 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A095778() {
    super(1, 10, k -> A095777.initialBases(k) == 9);
  }
}
