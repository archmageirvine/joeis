package irvine.oeis.a226;

import irvine.oeis.array.BoundedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226338 Number of nondecreasing -6..6 vectors of length n whose dot product with some other -6..6 vector equals n.
 * @author Gregory Morse
 */
public class A226338 extends ArraySelector {

  /** Construct the sequence. */
  public A226338() {
    super(1, new BoundedDotProducts(), 1, 1, n -> new int[] {n, 6}, true);
  }
}
