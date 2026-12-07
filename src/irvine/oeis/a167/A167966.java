package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167966 Signature sequence of phi^6 = 0.055728090000841..., where phi is the inverse golden ratio A094214.
 * @author Gregory Morse
 */
public class A167966 extends A023117 {

  /** Construct the sequence. */
  public A167966() {
    super(CR.PHI.inverse().pow(6));
  }
}
