package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002385;

/**
 * A109208 Palindromic primes p such that digit sum of p is a substring.
 * @author Gregory Morse
 */
public class A109208 extends FilterSequence {

  /** Construct the sequence. */
  public A109208() {
    super(1, new A002385(), n -> n.toString().contains(Functions.DIGIT_SUM.z(n).toString()));
  }
}
