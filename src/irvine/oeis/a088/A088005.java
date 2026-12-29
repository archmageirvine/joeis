package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A088005 Numbers whose abundance is (+-1) times a prime.
 * @author Sean A. Irvine
 */
public class A088005 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A088005() {
    super(1, k -> Functions.SIGMA1.z(k).subtract(2 * k).abs().isProbablePrime());
  }
}

