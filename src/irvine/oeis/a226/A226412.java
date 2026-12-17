package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226412 Number of nondecreasing -n..n vectors of length 4 whose dot product with some nondecreasing -n..n vector equals 4.
 * @author Gregory Morse
 */
public class A226412 extends ArraySelector {

  /** Construct the sequence. */
  public A226412() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.INCREASING), 1, 1, n -> new int[] {4, n}, true);
  }
}
