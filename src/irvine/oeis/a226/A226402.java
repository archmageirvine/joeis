package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226402 Number of nondecreasing -n..n vectors of length 5 whose dot product with some nonincreasing -n..n vector equals 5.
 * @author Gregory Morse
 */
public class A226402 extends ArraySelector {

  /** Construct the sequence. */
  public A226402() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.DECREASING), 1, 1, n -> new int[] {5, n}, true);
  }
}
