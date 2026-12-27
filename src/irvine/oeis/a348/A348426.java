package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A348426 Numbers k for which sigma(k) = k + k'', where k'' is the second derivative of k (A068346).
 * @author Gregory Morse
 */
public class A348426 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A348426() {
    super(1, 1, n -> Functions.SIGMA1.z(n).equals(Functions.ARD.z(Functions.ARD.z(n)).add(n)));
  }
}
