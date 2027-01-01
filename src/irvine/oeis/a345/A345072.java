package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A345072 Numbers k such that the sum of cubes of digits of both k and k-2 are primes.
 * @author Gregory Morse
 */
public class A345072 extends FilterSequence {

  /** Construct the sequence. */
  public A345072() {
    super(1, new A000027(), n -> n.compareTo(2) > 0 && Functions.DIGIT_SUM_CUBES.z(n).isProbablePrime() && Functions.DIGIT_SUM_CUBES.z(n.subtract(2)).isProbablePrime());
  }
}
