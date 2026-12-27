package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A281686 Numbers k such that A001222(k) = A001222(A003415(k)).
 * @author Gregory Morse
 */
public class A281686 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A281686() {
    super(1, 2, k -> Functions.BIG_OMEGA.l(k) == Functions.BIG_OMEGA.l(Functions.ARD.z(k)));
  }
}
