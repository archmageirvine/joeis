package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226425 Number of nondecreasing -n..n vectors of length 4 whose dot product with some lexicographically greater or equal nondecreasing -n..n vector equals 4.
 * @author Gregory Morse
 */
public class A226425 extends ArraySelector {

  /** Construct the sequence. */
  public A226425() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.LEXICOGRAPHIC), 1, 1, n -> new int[] {4, n}, true);
  }
}
