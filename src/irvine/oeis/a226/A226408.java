package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226408 Number of nondecreasing -5..5 vectors of length n whose dot product with some nondecreasing -5..5 vector equals n.
 * @author Gregory Morse
 */
public class A226408 extends ArraySelector {

  /** Construct the sequence. */
  public A226408() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.INCREASING), 1, 1, n -> new int[] {n, 5}, true);
  }
}
