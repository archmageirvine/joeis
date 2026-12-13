package irvine.oeis.a112;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A112568 Secondary diagonal of square table A112564 of generalized Flavius Josephus sieves.
 * @author Gregory Morse
 */
public class A112568 extends TriangleSelector {

  /** Construct the sequence. */
  public A112568() {
    super(1, new A112564(), 0, 0, n -> new int[] {2 * n - 1, n - 1}, true);
  }
}
