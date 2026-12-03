package irvine.oeis.a121;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A121413 Column 1 of triangle A121412, in which row n of T equals row (n-1) of T^(n+1) with an appended '1'.
 * @author Gregory Morse
 */
public class A121413 extends TriangleSelector {

  /** Construct the sequence. */
  public A121413() {
    super(0, new A121412(), 0, n -> new int[] {n + 1, 1});
  }
}
