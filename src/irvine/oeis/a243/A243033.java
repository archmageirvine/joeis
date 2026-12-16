package irvine.oeis.a243;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A243033 T(n,k)=Number of length n+3 0..k arrays with no four elements in a row with pattern abba (possibly a=b) and new values 0..k introduced in 0..k order.
 * @author Gregory Morse
 */
public class A243033 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A243033() {
    super(true, "abba", "aaaa");
  }
}
