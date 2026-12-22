package irvine.oeis.a164;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A164932 Prime numbers in which the sum of the largest digit and the smallest digit is also a prime.
 * @author Gregory Morse
 */
public class A164932 extends FilterSequence {

  /** Construct the sequence. */
  public A164932() {
    super(1, new A000040(), n -> Functions.DIGIT_MIN.z(10, n).add(Functions.DIGIT_MAX.z(10, n)).isProbablePrime());
  }
}
