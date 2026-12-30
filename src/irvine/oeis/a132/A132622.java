package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132622 Column 1 of triangle A132620.
 * @author Gregory Morse
 */
public class A132622 extends TriangleSelector {

  /** Construct the sequence. */
  public A132622() {
    super(0, new A132620(), 0, n -> new int[] {n + 1, 1});
  }
}
