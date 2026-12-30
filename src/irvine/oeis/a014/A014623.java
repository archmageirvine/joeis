package irvine.oeis.a014;

import irvine.oeis.a144.A144005;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A014623 Sequence arising from analysis of Levine's sequence A011784: essentially a duplicate of A144005.
 * @author Gregory Morse
 */
public class A014623 extends AffineSubsequence {

  /** Construct the sequence. */
  public A014623() {
    super(0, new A144005(), 1, 1);
  }
}
