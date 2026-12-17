package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226393 Number of nondecreasing -2..2 vectors of length n whose dot product with some nonincreasing -2..2 vector equals n.
 * @author Gregory Morse
 */
public class A226393 extends ArraySelector {

  /** Construct the sequence. */
  public A226393() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.DECREASING), 1, 1, n -> new int[] {n, 2}, true);
  }
}
