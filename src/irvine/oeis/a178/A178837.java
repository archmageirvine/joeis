package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A178837 Indices k such that the sum of the digits of Fibonacci(k) is a prime number.
 * @author Gregory Morse
 */
public class A178837 extends FilterSequence {

  /** Construct the sequence. */
  public A178837() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.DIGIT_SUM.z(10, Functions.FIBONACCI.z(n)).isProbablePrime());
  }
}
