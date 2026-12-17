package irvine.oeis.a226;

import irvine.oeis.array.BoundedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226335 Number of nondecreasing -3..3 vectors of length n whose dot product with some other -3..3 vector equals n.
 * @author Gregory Morse
 */
public class A226335 extends ArraySelector {

  /** Construct the sequence. */
  public A226335() {
    super(1, new BoundedDotProducts(), 1, 1, n -> new int[] {n, 3}, true);
  }
}
