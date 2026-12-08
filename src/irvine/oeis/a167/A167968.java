package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167968 Signature sequence of phi^4 = 0.14589803375032..., where phi is the golden ratio minus 1 (0.61803398874989...).
 * (0.61803398874989...).
 * @author Gregory Morse
 */
public class A167968 extends A023117 {

  /** Construct the sequence. */
  public A167968() {
    super(CR.PHI.inverse().pow(4));
  }
}
