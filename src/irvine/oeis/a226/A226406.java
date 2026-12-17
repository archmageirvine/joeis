package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226406 Number of nondecreasing -3..3 vectors of length n whose dot product with some nondecreasing -3..3 vector equals n.
 * @author Gregory Morse
 */
public class A226406 extends ArraySelector {

  /** Construct the sequence. */
  public A226406() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.INCREASING), 1, 1, n -> new int[] {n, 3}, true);
  }
}
