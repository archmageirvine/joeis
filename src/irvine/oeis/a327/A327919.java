package irvine.oeis.a327;

import irvine.oeis.prime.PrimeDates;

/**
 * A327919 The 17 pure prime dates of each leap year of the form concatenate(month,day) with month and day also prime numbers.
 * @author Georg Fischer
 */
public class A327919 extends PrimeDates {

  /** Construct the sequence. */
  public A327919() {
    super(true, false, false, true);
  }
}
