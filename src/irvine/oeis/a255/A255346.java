package irvine.oeis.a255;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.AdjacentFilterSequence;

/**
 * A255346 Numbers k such that k and k+1 both have at least two distinct prime factors.
 * @author Gregory Morse
 */
public class A255346 extends AdjacentFilterSequence {

  /** Construct the sequence. */
  public A255346() {
    super(1, new A000027(), n -> Functions.OMEGA.i(n) >= 2);
  }
}
