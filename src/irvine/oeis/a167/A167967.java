package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167967 Signature sequence of phi^5 = 0.090169943749474..., where phi is the inverse golden ratio A094214.
 * @author Gregory Morse
 */
public class A167967 extends A023117 {

  /** Construct the sequence. */
  public A167967() {
    super(CR.PHI.inverse().pow(5));
  }
}
