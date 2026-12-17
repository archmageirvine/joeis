package irvine.oeis.a014;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A014970 Expansion of (theta_3 / theta_4)^3.
 * @author Sean A. Irvine
 */
public class A014970 extends EtaProductSequence {

  /** Construct the sequence. */
  public A014970() {
    super(0, "[1,-12;2,18;4,-6]");
  }
}
