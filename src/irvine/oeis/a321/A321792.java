package irvine.oeis.a321;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A321792 Lesser of twin primes of the form 6*Fibonacci(k)-1.
 * @author Gregory Morse
 */
public class A321792 extends FilterSequence {

  /** Construct the sequence. */
  public A321792() {
    super(1, new SimpleTransformSequence(0, new A000045().skip(2), n -> n.multiply(6).subtract(1)), n -> n.isProbablePrime() && n.add(2).isProbablePrime());
  }
}
