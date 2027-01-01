package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultisetSelector;

/**
 * A343701 Prime numbers such that the product of their digits equals twice the number of their digits times the sum of their digits.
 * @author Gregory Morse
 */
public class A343701 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A343701() {
    super(1, true, false, "123456789", (digits, sum, product) -> product.equals(Z.valueOf(2L * digits.length).multiply(sum)));
  }

  @Override
  public Z next() {
    Z n;
    do {
      n = super.next();
    } while (!n.isProbablePrime());
    return n;
  }
}
