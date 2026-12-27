package irvine.oeis.a118;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A118276 Signature sequence of Phi^2 = 2.618033989... (A104457), where Phi is the golden ratio A001622.
 * @author Gregory Morse
 */
public class A118276 extends A023117 {

  /** Construct the sequence. */
  public A118276() {
    super(CR.PHI.square());
  }
}
