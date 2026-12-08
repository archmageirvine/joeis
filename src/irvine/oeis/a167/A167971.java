package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167971 Signature sequence of Phi^3 = 4.2360679774998..., where Phi is the golden ratio 1.6180339887499... .
 * @author Gregory Morse
 */
public class A167971 extends A023117 {

  /** Construct the sequence. */
  public A167971() {
    super(CR.PHI.pow(3));
  }
}
