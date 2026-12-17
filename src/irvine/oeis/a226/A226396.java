package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226396 Number of nondecreasing -5..5 vectors of length n whose dot product with some nonincreasing -5..5 vector equals n.
 * @author Gregory Morse
 */
public class A226396 extends ArraySelector {

  /** Construct the sequence. */
  public A226396() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.DECREASING), 1, 1, n -> new int[] {n, 5}, true);
  }
}
