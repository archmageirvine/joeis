package irvine.oeis.a327;

import irvine.oeis.prime.PrimeDates;

/**
 * A327920 The 16 pure prime dates of each year of the form concatenate(day,month) with month and day also prime numbers.
 * @author Georg Fischer
 */
public class A327920 extends PrimeDates {

  /** Construct the sequence. */
  public A327920() {
    super(false, true, false, true);
  }
}
