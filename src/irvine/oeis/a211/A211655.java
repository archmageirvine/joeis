package irvine.oeis.a211;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A211655 Down-sortable primes: Primes that are also primes after digits are sorted into decreasing order.
 * @author Gregory Morse
 */
public class A211655 extends FilterSequence {

  /** Construct the sequence. */
  public A211655() {
    super(1, new A000040(), p -> Functions.DIGIT_SORT_DESCENDING.z(10, p).isPrime());
  }
}
