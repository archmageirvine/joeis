package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226424 Number of nondecreasing -n..n vectors of length 3 whose dot product with some lexicographically greater than or equal to nondecreasing -n..n vector equals 3.
 * @author Gregory Morse
 */
public class A226424 extends ArraySelector {

  /** Construct the sequence. */
  public A226424() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.LEXICOGRAPHIC), 1, 1, n -> new int[] {3, n}, true);
  }
}
