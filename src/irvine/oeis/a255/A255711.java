package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255711 Number of length n 1..(3+2) arrays with no leading partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A255711 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255711() {
    super(Mode.ALPHABET, 5, Rule.NONPRIME, true);
  }
}
