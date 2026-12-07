package irvine.oeis.a373;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A373215 Signature sequence of Pi/2.
 * @author Gregory Morse
 */
public class A373215 extends A023117 {

  /** Construct the sequence. */
  public A373215() {
    super(CR.PI.divide(CR.TWO));
  }
}
