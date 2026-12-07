package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167964 Signature sequence of phi^8 = 0.021286236252208..., where phi is A094214.
 * @author Gregory Morse
 */
public class A167964 extends A023117 {

  /** Construct the sequence. */
  public A167964() {
    super(CR.PHI.inverse().pow(8));
  }
}
