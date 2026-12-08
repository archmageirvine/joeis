package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167965 Signature sequence of phi^7 = 0.034441853748633..., where phi is A094214.
 * @author Gregory Morse
 */
public class A167965 extends A023117 {

  /** Construct the sequence. */
  public A167965() {
    super(CR.PHI.inverse().pow(7));
  }
}
