package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226415 Number of nondecreasing -n..n vectors of length 7 whose dot product with some nondecreasing -n..n vector equals 7.
 * @author Gregory Morse
 */
public class A226415 extends ArraySelector {

  /** Construct the sequence. */
  public A226415() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.INCREASING), 1, 1, n -> new int[] {7, n}, true);
  }
}
