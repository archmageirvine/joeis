package irvine.oeis.a215;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A215059 Numbers n such that (sum of factorial of decimal digits of n) + (product of factorial of decimal digits of n) is prime.
 * @author Gregory Morse
 */
public class A215059 extends FilterSequence {

  /** Construct the sequence. */
  public A215059() {
    super(1, new A000027(), n -> {
      Z sum = Z.ZERO;
      Z product = Z.ONE;
      for (final char c : n.toString().toCharArray()) {
        final Z d = Functions.FACTORIAL.z(c - '0');
        sum = sum.add(d);
        product = product.multiply(d);
      }
      return sum.add(product).isProbablePrime();
    });
  }
}
