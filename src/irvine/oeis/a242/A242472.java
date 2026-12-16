package irvine.oeis.a242;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A242472 T(n,k)=Number of length n+2 0..k arrays with no three equal elements in a row and new values 0..k introduced in 0..k order.
 * @author Gregory Morse
 */
public class A242472 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A242472() {
    super(true, "aaa");
  }
}
