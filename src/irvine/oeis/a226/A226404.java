package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226404 Number of nondecreasing -n..n vectors of length 7 whose dot product with some nonincreasing -n..n vector equals 7.
 * @author Gregory Morse
 */
public class A226404 extends ArraySelector {

  /** Construct the sequence. */
  public A226404() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.DECREASING), 1, 1, n -> new int[] {7, n}, true);
  }
}
