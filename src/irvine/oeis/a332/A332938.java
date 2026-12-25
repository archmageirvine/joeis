package irvine.oeis.a332;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.triangle.WythoffRows;

/**
 * A332938 Indices of the primitive rows of the Wythoff array (A035513); see Comments.
 * @author Gregory Morse
 */
public class A332938 extends FilterSequence {

  /** Construct the sequence. */
  public A332938() {
    super(1, new A000027(), n -> WythoffRows.rowGcd(n).isOne());
  }
}
