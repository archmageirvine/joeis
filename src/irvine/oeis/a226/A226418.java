package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226418 Number of nondecreasing -4..4 vectors of length n whose dot product with some lexicographically greater or equal nondecreasing -4..4 vector equals n.
 * @author Gregory Morse
 */
public class A226418 extends ArraySelector {

  /** Construct the sequence. */
  public A226418() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.LEXICOGRAPHIC), 1, 1, n -> new int[] {n, 4}, true);
  }
}
