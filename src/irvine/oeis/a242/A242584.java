package irvine.oeis.a242;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A242584 T(n,k)=Number of length n+3 0..k arrays with no four elements in a row with pattern aabb (with a!=b) and new values 0..k introduced in 0..k order.
 * @author Gregory Morse
 */
public class A242584 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A242584() {
    super(true, "aabb");
  }
}
