package irvine.oeis.a104;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A104561 Column 0 of triangle A104560.
 * @author Gregory Morse
 */
public class A104561 extends TriangleSelector {

  /** Construct the sequence. */
  public A104561() {
    super(0, new A104560(), 0, n -> new int[] {n, 0});
  }
}
