package irvine.oeis.a360;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.triangle.WythoffRows;

/**
 * A360374 Indices of the nonprimitive rows of the Wythoff array (A035513); see Comments.
 * @author Gregory Morse
 */
public class A360374 extends FilterSequence {

  /** Construct the sequence. */
  public A360374() {
    super(1, new A000027(), n -> !WythoffRows.rowGcd(n).isOne());
  }
}
