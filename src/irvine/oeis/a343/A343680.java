package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005349;

/**
 * A343680 Niven (or Harshad) numbers which when divided by sum of their digits, give a quotient which is a Zuckerman number.
 * @author Gregory Morse
 */
public class A343680 extends FilterSequence {

  /** Construct the sequence. */
  public A343680() {
    super(1, new A005349(), n -> {
      final Z q = n.divide(Functions.DIGIT_SUM.z(n));
      final Z d = Functions.DIGIT_PRODUCT.z(q);
      return !d.isZero() && q.mod(d).isZero();
    });
  }
}
