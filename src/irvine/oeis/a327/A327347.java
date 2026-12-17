package irvine.oeis.a327;

import irvine.oeis.prime.PrimeDates;

/**
 * A327347 The 54 prime dates of each year of the form concatenate(day,month) with leading zero for months 1, 3, 7, 9 (no leading zero for days).
 * @author Georg Fischer
 */
public class A327347 extends PrimeDates {

  /** Construct the sequence. */
  public A327347() {
    super(false, true, true, false);
  }
}
