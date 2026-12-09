package irvine.oeis.a095;

import irvine.oeis.FilterNumberSequence;

/**
 * A095784 Values of n for which A095777(n) is 15 (those terms which are expressible in decimal digits for bases 2 through 16, but not for base 17).
 * through 16, but not for base 17).
 * @author Gregory Morse
 */
public class A095784 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A095784() {
    super(1, 10, k -> A095777.initialBases(k) == 15);
  }
}
