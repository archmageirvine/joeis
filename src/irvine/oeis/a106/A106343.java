package irvine.oeis.a106;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A106343 Column 0 of triangle A106342, which is the matrix inverse of the triangle A008278 of Stirling numbers of 2nd kind.
 * @author Gregory Morse
 */
public class A106343 extends TriangleSelector {

  /** Construct the sequence. */
  public A106343() {
    super(0, new A106342(), 0, n -> new int[] {n, 0});
  }
}
