package irvine.oeis.a167;

import irvine.oeis.a023.A023117;
import irvine.oeis.a219.A219300;

/**
 * A167289 Signature sequence of the smallest Salem number of degree 18 (A219300).
 * @author Gregory Morse
 */
public class A167289 extends A023117 {

  /** Construct the sequence. */
  public A167289() {
    super(new A219300().getCR());
  }
}
