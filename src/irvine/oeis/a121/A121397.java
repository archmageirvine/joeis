package irvine.oeis.a121;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A121397 Column 2 of triangle T=A121395, where column k of T equals column k of T^(2^k) shift down 1 row.
 * @author Gregory Morse
 */
public class A121397 extends TriangleSelector {

  /** Construct the sequence. */
  public A121397() {
    super(0, new A121395(), 0, n -> new int[] {n + 2, 2});
  }
}
