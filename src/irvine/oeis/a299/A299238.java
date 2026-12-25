package irvine.oeis.a299;

import irvine.oeis.recur.BinaryPowerTowers;

/**
 * A299238 a(n) = the index m satisfying t(m) = 5 - t(n), where t(n) is the n-th {2,3}-power tower; see Comments.
 * @author Gregory Morse
 */
public class A299238 extends BinaryPowerTowers {

  /** Construct the sequence. */
  public A299238() {
    super(Mode.COMPLEMENT);
  }
}
