package irvine.oeis.a327;

import irvine.oeis.prime.PrimeDates;

/**
 * A327918 The 16 pure prime dates of each non-leap year of the form concatenate(month,day) with month and day also prime numbers.
 * @author Georg Fischer
 */
public class A327918 extends PrimeDates {

  /** Construct the sequence. */
  public A327918() {
    super(false, false, false, true);
  }
}
