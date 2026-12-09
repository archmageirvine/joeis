package irvine.oeis.a095;

import irvine.oeis.FilterNumberSequence;

/**
 * A095786 Values of n for which A095777(n) is 17 (those terms which are expressible in decimal digits for bases 2 through 18, but not for base 19).
 * through 18, but not for base 19).
 * @author Gregory Morse
 */
public class A095786 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A095786() {
    super(1, 10, k -> A095777.initialBases(k) == 17);
  }
}
