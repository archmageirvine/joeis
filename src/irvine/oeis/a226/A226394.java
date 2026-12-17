package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226394 Number of nondecreasing -3..3 vectors of length n whose dot product with some nonincreasing -3..3 vector equals n.
 * @author Gregory Morse
 */
public class A226394 extends ArraySelector {

  /** Construct the sequence. */
  public A226394() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.DECREASING), 1, 1, n -> new int[] {n, 3}, true);
  }
}
