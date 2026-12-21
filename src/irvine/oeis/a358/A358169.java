package irvine.oeis.a358;

import irvine.oeis.PrimeIndexRows;

/**
 * A358169 Row n lists the first differences plus one of the prime indices of n with 1 prepended.
 * @author Gregory Morse
 */
public class A358169 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A358169() {
    super(2, p -> reverse(augmented(p)));
  }
}
