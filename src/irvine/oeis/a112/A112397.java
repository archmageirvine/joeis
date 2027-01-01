package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A112397 Primes of the form semiprime(n) + Fibonacci(n).
 * @author Gregory Morse
 */
public class A112397 extends FilterSequence {

  /** Construct the sequence. */
  public A112397() {
    super(1, new SimpleTransformSequence(1, new A001358(), (k, n) -> n.add(Functions.FIBONACCI.z(k))), n -> n.signum() > 0 && n.isProbablePrime());
  }
}
