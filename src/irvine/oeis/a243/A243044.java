package irvine.oeis.a243;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A243044 T(n,k)=Number of length n+3 0..k arrays with no four elements in a row with pattern abab (with a!=b) and new values 0..k introduced in 0..k order.
 * @author Gregory Morse
 */
public class A243044 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A243044() {
    super(true, "abab");
  }
}
