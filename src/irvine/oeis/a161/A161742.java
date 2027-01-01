package irvine.oeis.a161;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A161742 Third left hand column of the RSEG2 triangle A161739.
 * @author Gregory Morse
 */
public class A161742 extends TriangleSelector {

  /** Construct the sequence. */
  public A161742() {
    super(2, new A161739(), 0, n -> new int[] {n, 2});
  }
}
