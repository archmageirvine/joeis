package irvine.oeis.a243;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A243382 Number of length n+3 0..n arrays with no four elements in a row with pattern abba (with a!=b) and new values 0..n introduced in 0..n order.
 * @author Gregory Morse
 */
public class A243382 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A243382() {
    super(false, "abba");
  }
}
