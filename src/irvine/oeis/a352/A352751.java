package irvine.oeis.a352;

import irvine.oeis.a350.A350709;

/**
 * A352751 Modified Sisyphus function of order 4: a(n) is the concatenation of (number of digits of n)(number digits of n congruent to 0 modulo 4)(number of digits of n congruent to 1 modulo 4)(number of digits of n congruent to 2 modulo 4)(number of digits of n congruent to 3 modulo 4).
 * @author Gregory Morse
 */
public class A352751 extends A350709 {

  /** Construct the sequence. */
  public A352751() {
    super(4);
  }
}
