package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A309578 Multiplicative inverse of Fibonacci(prime(n)) modulo Fibonacci(prime(n+1)).
 * @author Gregory Morse
 */
public class A309578 extends LambdaSequence {

  /** Construct the sequence. */
  public A309578() {
    super(1, n -> Functions.FIBONACCI.z(Functions.PRIME.l(n)).modInverse(Functions.FIBONACCI.z(Functions.PRIME.l(n + 1))));
  }
}
