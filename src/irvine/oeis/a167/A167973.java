package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167973 Signature sequence of Phi^5 = 11.090169943749..., where Phi is the golden ratio 1.6180339887499... .
 * @author Gregory Morse
 */
public class A167973 extends A023117 {

  /** Construct the sequence. */
  public A167973() {
    super(CR.PHI.pow(5));
  }
}
