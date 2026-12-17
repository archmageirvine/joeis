package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226428 Number of nondecreasing -n..n vectors of length 7 whose dot product with some lexicographically greater or equal nondecreasing -n..n vector equals 7.
 * @author Gregory Morse
 */
public class A226428 extends ArraySelector {

  /** Construct the sequence. */
  public A226428() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.LEXICOGRAPHIC), 1, 1, n -> new int[] {7, n}, true);
  }
}
