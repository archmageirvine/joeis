package irvine.oeis.a243;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A243026 Number of length n+3 0..n arrays with no four elements in a row with pattern abba (possibly a=b) and new values 0..n introduced in 0..n order.
 * @author Gregory Morse
 */
public class A243026 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A243026() {
    super(false, "abba", "aaaa");
  }
}
