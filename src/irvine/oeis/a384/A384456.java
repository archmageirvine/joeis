package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A384456 Positive integers k such that (2^k - 1)^k + 2 is prime.
 * @author Gregory Morse
 */
public class A384456 extends FilterSequence {

  /** Construct the sequence. */
  public A384456() {
    super(1, new A000027(), k -> Z.TWO.pow(k).subtract(1).pow(k).add(2).isProbablePrime());
  }
}
