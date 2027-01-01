package irvine.oeis.a089;

import irvine.oeis.a011.A011557;
import irvine.oeis.a107.A107698;

/**
 * A089298 Smallest prime with digit product 10^n.
 * @author Gregory Morse
 */
public class A089298 extends A107698 {

  /** Construct the sequence. */
  public A089298() {
    super(0, new A011557());
  }
}
