package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226420 Number of nondecreasing -6..6 vectors of length n whose dot product with some lexicographically greater or equal nondecreasing -6..6 vector equals n.
 * @author Gregory Morse
 */
public class A226420 extends ArraySelector {

  /** Construct the sequence. */
  public A226420() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.LEXICOGRAPHIC), 1, 1, n -> new int[] {n, 6}, true);
  }
}
