package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A372438 Least binary index equals greatest prime index.
 * @author Gregory Morse
 */
public class A372438 extends FilterSequence {

  /** Construct the sequence. */
  public A372438() {
    super(1, new A000027().skip(), k -> Functions.PRIME_PI.l(Functions.GPF.z(k)) == k.getLowestSetBit() + 1L);
  }
}
