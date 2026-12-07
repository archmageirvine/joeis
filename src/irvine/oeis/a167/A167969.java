package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167969 Signature sequence of phi^3 = 0.23606797749979..., where phi is the golden ratio 0.61803398874989... .
 * @author Gregory Morse
 */
public class A167969 extends A023117 {

  /** Construct the sequence. */
  public A167969() {
    super(CR.PHI.inverse().pow(3));
  }
}
