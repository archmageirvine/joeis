package irvine.oeis.a121;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A121396 Column 1 of triangle T=A121395, where column k of T equals column k of T^(2^k) shift down 1 row.
 * @author Gregory Morse
 */
public class A121396 extends TriangleSelector {

  /** Construct the sequence. */
  public A121396() {
    super(0, new A121395(), 0, n -> new int[] {n + 1, 1});
  }
}
