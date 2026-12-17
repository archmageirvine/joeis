package irvine.oeis.a226;

import irvine.oeis.array.BoundedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226344 Number of nondecreasing -n..n vectors of length 5 whose dot product with some other -n..n vector equals 5.
 * @author Gregory Morse
 */
public class A226344 extends ArraySelector {

  /** Construct the sequence. */
  public A226344() {
    super(1, new BoundedDotProducts(), 1, 1, n -> new int[] {5, n}, true);
  }
}
