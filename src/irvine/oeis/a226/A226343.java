package irvine.oeis.a226;

import irvine.oeis.array.BoundedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226343 Number of nondecreasing -n..n vectors of length 4 whose dot product with some other -n..n vector equals 4.
 * @author Gregory Morse
 */
public class A226343 extends ArraySelector {

  /** Construct the sequence. */
  public A226343() {
    super(1, new BoundedDotProducts(), 1, 1, n -> new int[] {4, n}, true);
  }
}
