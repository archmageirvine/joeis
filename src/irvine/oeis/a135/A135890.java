package irvine.oeis.a135;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A135890
 * @author Gregory Morse
 */
public class A135890 extends TriangleSelector {

  /** Construct the sequence. */
  public A135890() {
    super(0, new A135888(), 0, 0, n -> new int[] {n + 1, 1}, true);
  }
}
