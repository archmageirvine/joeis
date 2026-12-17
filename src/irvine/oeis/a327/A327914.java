package irvine.oeis.a327;

import irvine.oeis.prime.PrimeDates;

/**
 * A327914 The 58 prime dates of each non-leap year of the form concatenate(month,day) with leading zero for days 1..9.
 * @author Georg Fischer
 */
public class A327914 extends PrimeDates {

  /** Construct the sequence. */
  public A327914() {
    super(false, false, true, false);
  }
}
