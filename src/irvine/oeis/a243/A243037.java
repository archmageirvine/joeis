package irvine.oeis.a243;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A243037 Number of length n+3 0..n arrays with no four elements in a row with pattern abab (with a!=b) and new values 0..n introduced in 0..n order.
 * @author Gregory Morse
 */
public class A243037 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A243037() {
    super(false, "abab");
  }
}
