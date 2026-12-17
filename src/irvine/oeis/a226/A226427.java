package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226427 Number of nondecreasing -n..n vectors of length 6 whose dot product with some lexicographically greater or equal nondecreasing -n..n vector equals 6.
 * @author Gregory Morse
 */
public class A226427 extends ArraySelector {

  /** Construct the sequence. */
  public A226427() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.LEXICOGRAPHIC), 1, 1, n -> new int[] {6, n}, true);
  }
}
