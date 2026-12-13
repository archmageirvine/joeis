package irvine.oeis.a112;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A112565
 * @author Gregory Morse
 */
public class A112565 extends TriangleSelector {

  /** Construct the sequence. */
  public A112565() {
    super(0, new A112564(), 0, 0, n -> new int[] {2 * n, n}, true);
  }
}
