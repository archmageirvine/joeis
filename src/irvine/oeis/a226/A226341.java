package irvine.oeis.a226;

import irvine.oeis.array.BoundedDotProducts;
import irvine.oeis.triangle.ArraySelector;

/**
 * A226341 Number of nondecreasing -n..n vectors of length 2 whose dot product with some other -n..n vector equals 2.
 * @author Gregory Morse
 */
public class A226341 extends ArraySelector {

  /** Construct the sequence. */
  public A226341() {
    super(1, new BoundedDotProducts(), 1, 1, n -> new int[] {2, n}, true);
  }
}
