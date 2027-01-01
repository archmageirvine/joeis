package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A360073 a(n) is the greatest divisor of n divisible by the product of its own digits.
 * @author Gregory Morse
 */
public class A360073 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A360073() {
    super(1, Z.ONE, Z::max, (n, d) -> {
      final Z prod = Functions.DIGIT_PRODUCT.z(d);
      return !prod.isZero() && d.mod(prod).isZero() ? d : Z.ONE;
    });
  }
}
