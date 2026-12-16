package irvine.oeis.a243;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A243607 T(n,k) = Number of length n+2 0..k arrays with no three elements in a row with pattern aba (with a!=b) and new values 0..k introduced in 0..k order.
 * @author Gregory Morse
 */
public class A243607 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A243607() {
    super(true, "aba");
  }
}
