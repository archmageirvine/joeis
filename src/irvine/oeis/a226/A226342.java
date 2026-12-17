package irvine.oeis.a226;

import irvine.oeis.array.BoundedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226342 Number of nondecreasing -n..n vectors of length 3 whose dot product with some other -n..n vector equals 3.
 * @author Gregory Morse
 */
public class A226342 extends ArraySelector {

  /** Construct the sequence. */
  public A226342() {
    super(1, new BoundedDotProducts(), 1, 1, n -> new int[] {3, n}, true);
  }
}
