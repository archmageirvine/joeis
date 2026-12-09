package irvine.oeis.a331;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331548 15-adic integer x = ...2AA66B44A40E43797853AD13 satisfying x^5 = x; also x^3 = -x; (x^2)^3 = x^2 = A331550; (x^4)^2 = x^4 = A331549.
 * A331550; (x^4)^2 = x^4 = A331549.
 * @author Gregory Morse
 */
public class A331548 extends LambdaSequence {

  /** Construct the sequence. */
  public A331548() {
    super(0, HenselRoot.polynomial(15, 1, Z.valueOf(3), 0, -1, 0, 0, 0, 1).digits(0));
  }
}
