package irvine.oeis.a232;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A232728 Primes p such that the concatenation p123456789 is prime.
 * @author Gregory Morse
 */
public class A232728 extends FilterSequence {

  /** Construct the sequence. */
  public A232728() {
    super(1, new A000040(), n -> n.multiply(Z.valueOf(10).pow(9)).add(123456789).isProbablePrime());
  }
}
