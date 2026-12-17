package irvine.oeis.a226;

import irvine.oeis.array.BoundedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226345 Number of nondecreasing -n..n vectors of length 6 whose dot product with some other -n..n vector equals 6.
 * @author Gregory Morse
 */
public class A226345 extends ArraySelector {

  /** Construct the sequence. */
  public A226345() {
    super(1, new BoundedDotProducts(), 1, 1, n -> new int[] {6, n}, true);
  }
}
