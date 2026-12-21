package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;
import irvine.oeis.a181.A181819;

/**
 * A353394 Product of prime shadows of prime indices of n (with multiplicity).
 * @author Gregory Morse
 */
public class A353394 extends HeinzWords {

  private static final A181819 SHADOW = new A181819();

  /** Construct the sequence. */
  public A353394() {
    super(p -> {
      Z product = Z.ONE;
      for (final int v : p) {
        product = product.multiply(SHADOW.a(v));
      }
      return product;
    });
  }
}
