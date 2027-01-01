package irvine.oeis.a179;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A179055 Numbers k such that the product of all numbers formed by cyclically permuting digits of k is a square.
 * @author Gregory Morse
 */
public class A179055 extends FilterSequence {

  /** Construct the sequence. */
  public A179055() {
    super(1, new A000027(), n -> {
      final String s = n.toString();
      final String doubled = s + s;
      Z product = Z.ONE;
      for (int k = 0; k < s.length(); ++k) {
        product = product.multiply(new Z(doubled.substring(k, k + s.length())));
      }
      return Predicates.SQUARE.is(product);
    });
  }
}
