package irvine.oeis.a243;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A243599 Number of length n+2 0..n arrays with no three elements in a row with pattern aba (with a!=b) and new values 0..n introduced in 0..n order.
 * @author Gregory Morse
 */
public class A243599 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A243599() {
    super(false, "aba");
  }
}
