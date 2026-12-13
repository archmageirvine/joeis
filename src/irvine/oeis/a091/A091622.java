package irvine.oeis.a091;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A091622 Column 1 of triangle A091615.
 * @author Gregory Morse
 */
public class A091622 extends TriangleSelector {

  /** Construct the sequence. */
  public A091622() {
    super(1, new A091615(), 1, n -> new int[] {n, 1});
  }
}
