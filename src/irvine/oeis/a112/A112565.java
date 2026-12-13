package irvine.oeis.a112;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A112565 Main diagonal of square table A112564 of generalized Flavius Josephus sieves.
 * @author Gregory Morse
 */
public class A112565 extends TriangleSelector {

  /** Construct the sequence. */
  public A112565() {
    super(0, new A112564(), 0, 0, n -> new int[] {2 * n, n}, true);
  }
}
