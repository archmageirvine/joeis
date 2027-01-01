package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.AdjacentFilterSequence;

/**
 * A140078 Numbers k such that k and k+1 have 4 distinct prime factors.
 * @author Gregory Morse
 */
public class A140078 extends AdjacentFilterSequence {

  /** Construct the sequence. */
  public A140078() {
    super(1, new A000027(), n -> Functions.OMEGA.i(n) == 4);
  }
}
