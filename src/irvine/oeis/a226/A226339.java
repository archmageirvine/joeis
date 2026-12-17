package irvine.oeis.a226;

import irvine.oeis.array.BoundedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226339 Number of nondecreasing -7..7 vectors of length n whose dot product with some other -7..7 vector equals n.
 * @author Gregory Morse
 */
public class A226339 extends ArraySelector {

  /** Construct the sequence. */
  public A226339() {
    super(1, new BoundedDotProducts(), 1, 1, n -> new int[] {n, 7}, true);
  }
}
