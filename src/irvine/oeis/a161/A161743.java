package irvine.oeis.a161;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A161743 Fourth left hand column of the RSEG2 triangle A161739.
 * @author Gregory Morse
 */
public class A161743 extends TriangleSelector {

  /** Construct the sequence. */
  public A161743() {
    super(3, new A161739(), 0, n -> new int[] {n, 3});
  }
}
