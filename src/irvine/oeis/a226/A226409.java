package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226409 Number of nondecreasing -6..6 vectors of length n whose dot product with some nondecreasing -6..6 vector equals n.
 * @author Gregory Morse
 */
public class A226409 extends ArraySelector {

  /** Construct the sequence. */
  public A226409() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.INCREASING), 1, 1, n -> new int[] {n, 6}, true);
  }
}
