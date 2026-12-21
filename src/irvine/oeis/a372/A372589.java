package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A372589 Numbers k &gt; 1 such that (greatest binary index of k) + (greatest prime index of k) is even.
 * @author Gregory Morse
 */
public class A372589 extends FilterSequence {

  /** Construct the sequence. */
  public A372589() {
    super(1, new A000027().skip(), n -> Functions.PRIME_PI.z(Functions.GPF.z(n)).testBit(0) == ((n.bitLength() & 1) != 0));
  }
}
