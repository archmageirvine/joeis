package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A373599 Numbers k such that k and A327860(k) are both multiples of 3, where A327860 is the arithmetic derivative of the primorial base exp-function.
 * @author Gregory Morse
 */
public class A373599 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A373599() {
    super(1, 0, 3, n -> Functions.ARD.z(Functions.PRIMORIAL_BASE_EXP.z(n)).mod(3) == 0);
  }
}
