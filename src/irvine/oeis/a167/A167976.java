package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167976 Signature sequence of Phi^8 = 46.978713763748..., where Phi is the golden ratio 1.6180339887499... .
 * @author Gregory Morse
 */
public class A167976 extends A023117 {

  /** Construct the sequence. */
  public A167976() {
    super(CR.PHI.pow(8));
  }
}
