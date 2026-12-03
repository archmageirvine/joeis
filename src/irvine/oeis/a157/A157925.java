package irvine.oeis.a157;

import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.a090.A090822;

/**
 * A157925 a(n) = A090822(22n-11), a "decimation" of Gijswijt's sequence.
 * @author Gregory Morse
 */
public class A157925 extends AffineSubsequence {

  /** Construct the sequence. */
  public A157925() {
    super(1, new A090822(), 22, -11);
  }
}
