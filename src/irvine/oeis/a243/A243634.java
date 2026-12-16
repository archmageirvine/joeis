package irvine.oeis.a243;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A243634 Number of length n+2 0..n arrays with no three unequal elements in a row and new values 0..n introduced in 0..n order.
 * @author Gregory Morse
 */
public class A243634 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A243634() {
    super(false, "abc");
  }
}
