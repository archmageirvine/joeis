package irvine.oeis.a120;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120817 10-adic integer x=...07839804103263499879186432 satisfying x^5 = x; also x^3 = -x = A120818; (x^2)^3 = x^2 = A091664; (x^4)^2 = x^4 = A018248.
 * x^2 = A091664; (x^4)^2 = x^4 = A018248.
 * @author Gregory Morse
 */
public class A120817 extends LambdaSequence {

  /** Construct the sequence. */
  public A120817() {
    super(0, HenselRoot.polynomial(10, 1, Z.valueOf(2), 0, -1, 0, 0, 0, 1).digits(0));
  }
}
