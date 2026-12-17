package irvine.oeis.a226;

import irvine.oeis.array.BoundedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226336 Number of nondecreasing -4..4 vectors of length n whose dot product with some other -4..4 vector equals n.
 * @author Gregory Morse
 */
public class A226336 extends ArraySelector {

  /** Construct the sequence. */
  public A226336() {
    super(1, new BoundedDotProducts(), 1, 1, n -> new int[] {n, 4}, true);
  }
}
