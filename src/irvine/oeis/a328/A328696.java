package irvine.oeis.a328;

import irvine.oeis.triangle.WythoffRows;
import irvine.oeis.triangle.WythoffRows.Array;

/**
 * A328696 Rectangular array R read by descending antidiagonals:  apply x -&gt; (x+1)/2 to each odd term of the Wythoff array (A035513), and delete all others.
 * @author Gregory Morse
 */
public class A328696 extends Array {

  private A328696(final WythoffRows rows) {
    super((n, k) -> rows.parity(n, k, true));
  }

  /** Construct the sequence. */
  public A328696() {
    this(new WythoffRows());
  }
}
