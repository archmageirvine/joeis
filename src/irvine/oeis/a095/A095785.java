package irvine.oeis.a095;

import irvine.oeis.FilterNumberSequence;

/**
 * A095785 Values of n for which A095777(n) is 16 (those terms which are expressible in decimal digits for bases 2 through 17, but not for base 18).
 * through 17, but not for base 18).
 * @author Gregory Morse
 */
public class A095785 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A095785() {
    super(1, 10, k -> A095777.initialBases(k) == 16);
  }
}
