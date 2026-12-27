package irvine.oeis.a375;

import irvine.oeis.a350.A350709;

/**
 * A375208 Modified Sisyphus function of order 5: a(n) is the concatenation of the number of digits in n with the number of digits of n congruent to k modulo 5 for each k from 0 to 4 in turn.
 * @author Gregory Morse
 */
public class A375208 extends A350709 {

  /** Construct the sequence. */
  public A375208() {
    super(5);
  }
}
