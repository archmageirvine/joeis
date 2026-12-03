package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132849 Column 3 of triangle A132845.
 * @author Gregory Morse
 */
public class A132849 extends TriangleSelector {

  /** Construct the sequence. */
  public A132849() {
    super(0, new A132845(), 0, n -> new int[] {n + 3, 3});
  }
}
