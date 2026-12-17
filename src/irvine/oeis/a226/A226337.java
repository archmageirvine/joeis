package irvine.oeis.a226;

import irvine.oeis.array.BoundedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226337 Number of nondecreasing -5..5 vectors of length n whose dot product with some other -5..5 vector equals n.
 * @author Gregory Morse
 */
public class A226337 extends ArraySelector {

  /** Construct the sequence. */
  public A226337() {
    super(1, new BoundedDotProducts(), 1, 1, n -> new int[] {n, 5}, true);
  }
}
