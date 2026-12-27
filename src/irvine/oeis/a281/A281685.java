package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A281685 Numbers k such that A001221(k) = A001221(A003415(k)).
 * @author Gregory Morse
 */
public class A281685 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A281685() {
    super(1, 2, k -> Functions.OMEGA.l(k) == Functions.OMEGA.l(Functions.ARD.z(k)));
  }
}
