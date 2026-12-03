package irvine.oeis.a127;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A127134 Central terms of triangle A127126; a(n) = A127126(2n,n).
 * @author Gregory Morse
 */
public class A127134 extends TriangleSelector {

  /** Construct the sequence. */
  public A127134() {
    super(0, new A127126(), 0, n -> new int[] {2 * n, n});
  }
}
