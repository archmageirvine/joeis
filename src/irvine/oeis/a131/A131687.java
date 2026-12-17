package irvine.oeis.a131;

import irvine.oeis.prime.PrimeDates;

/**
 * A131687 Days of the year that are prime numbers in format mmdd (2-digit month followed by 2-digit day).
 * @author Georg Fischer
 */
public class A131687 extends PrimeDates {

  /** Construct the sequence. */
  public A131687() {
    super(true, false, true, false);
  }
}
