package irvine.oeis.a095;

import irvine.oeis.FilterNumberSequence;

/**
 * A095783 Values of n for which A095777(n) is 14 (those terms which are expressible in decimal digits for bases 2 through 15, but not for base 16).
 * through 15, but not for base 16).
 * @author Gregory Morse
 */
public class A095783 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A095783() {
    super(1, 10, k -> A095777.initialBases(k) == 14);
  }
}
