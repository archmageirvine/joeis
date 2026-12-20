package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002808;

/**
 * A343459 Numbers that can be expressed both as the product of two consecutive composite numbers and as the product of three consecutive composite numbers.
 * @author Georg Fischer
 */
public class A343459 extends FiniteSequence {

  /** Construct the sequence. */
  public A343459() {
    super(1, FINITE, new Z[0]);
    final A002808 pairs = new A002808();
    final A002808 triples = new A002808();
    Z a = pairs.next();
    Z b = pairs.next();
    Z x = triples.next();
    Z y = triples.next();
    // Merge the increasing products until all three intersections (OEIS, keyword full).
    while (size() < 3) {
      final Z z = triples.next();
      final Z product = x.multiply(y).multiply(z);
      while (a.multiply(b).compareTo(product) < 0) {
        a = b;
        b = pairs.next();
      }
      if (a.multiply(b).equals(product)) {
        add(product);
      }
      x = y;
      y = z;
    }
  }
}
