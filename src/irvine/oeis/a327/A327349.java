package irvine.oeis.a327;

import irvine.oeis.prime.PrimeDates;

/**
 * A327349 The 67 prime dates in each leap year of the form concatenate (month,day) without leading zeros for days.
 * @author Georg Fischer
 */
public class A327349 extends PrimeDates {

  /** Construct the sequence. */
  public A327349() {
    super(true, false, false, false);
  }
}
