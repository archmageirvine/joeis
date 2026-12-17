package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226414 Number of nondecreasing -n..n vectors of length 6 whose dot product with some nondecreasing -n..n vector equals 6.
 * @author Gregory Morse
 */
public class A226414 extends ArraySelector {

  /** Construct the sequence. */
  public A226414() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.INCREASING), 1, 1, n -> new int[] {6, n}, true);
  }
}
