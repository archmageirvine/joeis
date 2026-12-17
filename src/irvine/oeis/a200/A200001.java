package irvine.oeis.a200;

import java.util.ArrayList;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A200001 Numbers that are the product of distinct decimal digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A200001 extends FiniteSequence {

  /** Construct the sequence. */
  public A200001() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> products = new TreeSet<>();
    products.add(Z.ONE);
    for (int digit = 0; digit <= 9; ++digit) {
      for (final Z product : new ArrayList<>(products)) {
        products.add(product.multiply(digit));
      }
    }
    for (final Z product : products) {
      add(product);
    }
  }
}
