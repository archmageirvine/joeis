package irvine.oeis.a115;

import irvine.oeis.a079.A079000;

/**
 * A115841
 * @author Gregory Morse
 */
public class A115841 extends A079000 {

  /** Construct the sequence. */
  public A115841() {
    // The first term in the block starting at 7n has zero-based index a(n).
    super(0, 1, 1, n -> n.mod(7) == 0);
    setOffset(1);
  }
}
