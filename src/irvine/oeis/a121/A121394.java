package irvine.oeis.a121;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A121394 Column 3 of triangle A121391, where column k of T=A121391 equals column k of T^(k+1) shift down 1 row.
 * @author Gregory Morse
 */
public class A121394 extends TriangleSelector {

  /** Construct the sequence. */
  public A121394() {
    super(0, new A121391(), 0, n -> new int[] {n + 3, 3});
  }
}
