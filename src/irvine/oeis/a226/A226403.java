package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226403 Number of nondecreasing -n..n vectors of length 6 whose dot product with some nonincreasing -n..n vector equals 6.
 * @author Gregory Morse
 */
public class A226403 extends ArraySelector {

  /** Construct the sequence. */
  public A226403() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.DECREASING), 1, 1, n -> new int[] {6, n}, true);
  }
}
