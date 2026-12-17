package irvine.oeis.a226;

import irvine.oeis.array.OrderedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226426 Number of nondecreasing -n..n vectors of length 5 whose dot product with some lexicographically greater or equal nondecreasing -n..n vector equals 5.
 * @author Gregory Morse
 */
public class A226426 extends ArraySelector {

  /** Construct the sequence. */
  public A226426() {
    super(1, new OrderedDotProducts(OrderedDotProducts.Order.LEXICOGRAPHIC), 1, 1, n -> new int[] {5, n}, true);
  }
}
