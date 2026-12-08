package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A167974 Signature sequence of Phi^6 = 17.944271909999..., where Phi is the golden ratio 1.6180339887499... .
 * @author Gregory Morse
 */
public class A167974 extends A023117 {

  /** Construct the sequence. */
  public A167974() {
    super(CR.PHI.pow(6));
  }
}
