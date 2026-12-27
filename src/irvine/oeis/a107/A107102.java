package irvine.oeis.a107;

import irvine.oeis.a100.A100862;
import irvine.oeis.triangle.Inverse;

/**
 * A107102 Matrix inverse of A100862.
 * @author Gregory Morse
 */
public class A107102 extends Inverse {

  /** Construct the sequence. */
  public A107102() {
    super(0, new A100862());
  }
}
