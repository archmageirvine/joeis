package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A372440 Numbers k such that the least binary index of k plus the least prime index of k is even.
 * @author Gregory Morse
 */
public class A372440 extends FilterSequence {

  /** Construct the sequence. */
  public A372440() {
    super(1, new A000027().skip(), k -> Functions.PRIME_PI.z(Functions.LPF.z(k)).isEven() == ((k.getLowestSetBit() & 1) != 0));
  }
}
