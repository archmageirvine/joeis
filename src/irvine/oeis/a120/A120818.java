package irvine.oeis.a120;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120818 10-adic integer x=...92160195896736500120813568 satisfying x^5 = x; also x^3 = -x = A120817; (x^2)^3 = x^2 = A091664; (x^4)^2 = x^4 = A018248.
 * x^2 = A091664; (x^4)^2 = x^4 = A018248.
 * @author Gregory Morse
 */
public class A120818 extends LambdaSequence {

  /** Construct the sequence. */
  public A120818() {
    super(0, HenselRoot.polynomial(10, 1, Z.valueOf(8), 0, -1, 0, 0, 0, 1).digits(0));
  }
}
