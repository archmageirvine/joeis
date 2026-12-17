package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226401 Number of nondecreasing -n..n vectors of length 4 whose dot product with some nonincreasing -n..n vector equals 4.
 * @author Gregory Morse
 */
public class A226401 extends ArraySelector {

  /** Construct the sequence. */
  public A226401() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.DECREASING), 1, 1, n -> new int[] {4, n}, true);
  }
}
