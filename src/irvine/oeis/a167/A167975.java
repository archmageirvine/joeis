package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167975 Signature sequence of Phi^7 = 29.034441853749..., where Phi is the golden ratio 1.6180339887499... .
 * @author Gregory Morse
 */
public class A167975 extends A023117 {

  /** Construct the sequence. */
  public A167975() {
    super(CR.PHI.pow(7));
  }
}
