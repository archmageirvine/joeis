package irvine.oeis.a226;

import irvine.oeis.array.BoundedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226346 Number of nondecreasing -n..n vectors of length 7 whose dot product with some other -n..n vector equals 7.
 * @author Gregory Morse
 */
public class A226346 extends ArraySelector {

  /** Construct the sequence. */
  public A226346() {
    super(1, new BoundedDotProducts(), 1, 1, n -> new int[] {7, n}, true);
  }
}
