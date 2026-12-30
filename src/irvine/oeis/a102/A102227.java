package irvine.oeis.a102;

import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A102227 Column 1 of triangular matrix A102225, in which row k is formed from the first differences of row (k-1) of its matrix square (A102228).
 * @author Gregory Morse
 */
public class A102227 extends PrependSequence {

  /** Construct the sequence. */
  public A102227() {
    super(0, new TriangleSelector(1, new A102225(), 0, n -> new int[] {n, 1}), 0);
  }
}
