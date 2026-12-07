package irvine.oeis.a167;

import irvine.oeis.a023.A023117;
import irvine.oeis.a086.A086106;

/**
 * A167287 Signature sequence of Pisot number 1.3802775690976206... (A086106).
 * @author Gregory Morse
 */
public class A167287 extends A023117 {

  /** Construct the sequence. */
  public A167287() {
    super(new A086106().getCR());
  }
}
