package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a363.A363242;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A341433 Numbers that are divisible by the product of their digits in primorial base representation.
 * @author Gregory Morse
 */
public class A341433 extends FilterSequence {

  /** Construct the sequence. */
  public A341433() {
    super(1, new A363242(), A341433::divisible);
  }

  private static boolean divisible(final Z n) {
    final Z product = PrimorialDigits.digits(n).stream().reduce(Z.ONE, Z::multiply);
    return !product.isZero() && n.mod(product).isZero();
  }
}
