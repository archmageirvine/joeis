package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167970 Signature sequence of phi^2 = 0.38196601125011..., where phi is the golden ratio 0.61803398874989... .
 * @author Gregory Morse
 */
public class A167970 extends A023117 {

  /** Construct the sequence. */
  public A167970() {
    super(CR.PHI.inverse().square());
  }
}
