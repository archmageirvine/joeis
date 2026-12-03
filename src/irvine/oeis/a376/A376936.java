package irvine.oeis.a376;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A376936 Powerful numbers divisible by cubes of 2 distinct primes.
 * @author Gregory Morse
 */
public class A376936 extends FilterSequence {

  /** Construct the sequence. */
  public A376936() {
    super(1, new A001694(), n -> PowerfulNumberUtils.countExponents(n, e -> e >= 3) >= 2);
  }
}
