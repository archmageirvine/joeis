package irvine.oeis.a121;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A121414 Column 2 of triangle A121412, in which row n of T=A121412 equals row (n-1) of T^(n+1) with an appended '1'.
 * '1'.
 * @author Gregory Morse
 */
public class A121414 extends TriangleSelector {

  /** Construct the sequence. */
  public A121414() {
    super(0, new A121412(), 0, n -> new int[] {n + 2, 2});
  }
}
