package irvine.oeis.a242;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A242549 T(n,k)=Number of length n+3 0..k arrays with no four elements in a row with pattern aabb (possibly a=b) and new values 0..k introduced in 0..k order.
 * @author Gregory Morse
 */
public class A242549 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A242549() {
    super(true, "aabb", "aaaa");
  }
}
