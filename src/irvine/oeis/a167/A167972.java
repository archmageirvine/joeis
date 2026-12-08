package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167972 Signature sequence of Phi^4 = 6.8541019662497..., where Phi is the golden ratio 1.6180339887499... .
 * @author Gregory Morse
 */
public class A167972 extends A023117 {

  /** Construct the sequence. */
  public A167972() {
    super(CR.PHI.pow(4));
  }
}
