package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A158075 Prime numbers p such that (the largest digit of p) - (the smallest digit of p) is prime.
 * @author Gregory Morse
 */
public class A158075 extends FilterSequence {

  /** Construct the sequence. */
  public A158075() {
    super(1, new A000040(), n ->
      Functions.DIGIT_MAX.z(10, n).subtract(Functions.DIGIT_MIN.z(10, n)).isProbablePrime());
  }
}
