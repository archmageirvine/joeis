package irvine.oeis.a211;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A211654 Primes that remain prime when their digits are sorted into nondecreasing order.
 * @author Gregory Morse
 */
public class A211654 extends FilterSequence {

  /** Construct the sequence. */
  public A211654() {
    super(1, new A000040(), p -> Functions.DIGIT_SORT_ASCENDING.z(10, p).isPrime());
  }
}
