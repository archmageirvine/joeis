package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226399 Number of nondecreasing -n..n vectors of length 2 whose dot product with some nonincreasing -n..n vector equals 2.
 * @author Gregory Morse
 */
public class A226399 extends ArraySelector {

  /** Construct the sequence. */
  public A226399() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.DECREASING), 1, 1, n -> new int[] {2, n}, true);
  }
}
