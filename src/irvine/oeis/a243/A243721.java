package irvine.oeis.a243;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A243721 Number of length n+2 0..n arrays with no three unequal elements in a row and no three equal elements in a row and new values 0..n introduced in 0..n order.
 * @author Gregory Morse
 */
public class A243721 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A243721() {
    super(false, "aaa", "abc");
  }
}
