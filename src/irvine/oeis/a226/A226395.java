package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226395 Number of nondecreasing -4..4 vectors of length n whose dot product with some nonincreasing -4..4 vector equals n.
 * @author Gregory Morse
 */
public class A226395 extends ArraySelector {

  /** Construct the sequence. */
  public A226395() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.DECREASING), 1, 1, n -> new int[] {n, 4}, true);
  }
}
