package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A372439 Numbers k such that the least binary index of k plus the least prime index of k is odd.
 * @author Gregory Morse
 */
public class A372439 extends FilterSequence {

  /** Construct the sequence. */
  public A372439() {
    super(1, new A000027().skip(), k -> Functions.PRIME_PI.z(Functions.LPF.z(k)).isOdd() == ((k.getLowestSetBit() & 1) != 0));
  }
}
