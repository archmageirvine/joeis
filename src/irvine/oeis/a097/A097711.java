package irvine.oeis.a097;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A097711 Column 1 of triangle A097710, in which row (n) is formed from the sums of the adjacent terms in row (n-1) of the matrix square of A097710.
 * @author Gregory Morse
 */
public class A097711 extends TriangleSelector {

  /** Construct the sequence. */
  public A097711() {
    super(0, new A097710(), 0, n -> new int[] {n + 1, 1});
  }
}
