package irvine.oeis.a243;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A243641 T(n,k)=Number of length n+2 0..k arrays with no three unequal elements in a row and new values 0..k introduced in 0..k order.
 * @author Gregory Morse
 */
public class A243641 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A243641() {
    super(true, "abc");
  }
}
