package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002473;

/**
 * A257554 Numbers k such that A007954(k) divides k and k divides A007954(k)^2.
 * @author Gregory Morse
 */
public class A257554 extends FilterSequence {

  /** Construct the sequence. */
  public A257554() {
    super(1, new A002473(), n -> {
      final Z p = Functions.DIGIT_PRODUCT.z(n);
      return !p.isZero() && n.mod(p).isZero() && p.square().mod(n).isZero();
    });
  }
}
