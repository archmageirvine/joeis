package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A190997 Product of digits of all the divisors of n.
 * @author Gregory Morse
 */
public class A190997 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A190997() {
    super(1, Z.ONE, Z::multiply, (n, d) -> Functions.DIGIT_PRODUCT.z(d));
  }
}
