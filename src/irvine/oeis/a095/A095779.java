package irvine.oeis.a095;

import irvine.oeis.FilterNumberSequence;

/**
 * A095779 Values of n for which A095777(n) is 10 (those terms which are expressible in decimal digits for bases 2 through 11, but not for base 12).
 * through 11, but not for base 12).
 * @author Gregory Morse
 */
public class A095779 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A095779() {
    super(1, 10, k -> A095777.initialBases(k) == 10);
  }
}
