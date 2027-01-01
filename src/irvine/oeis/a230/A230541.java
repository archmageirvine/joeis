package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A230541 Numbers n such that the digits of sigma(n) are a permutation of those of sigma*(n), where sigma*(n) is the sum of anti-divisors of n (A066417).
 * @author Gregory Morse
 */
public class A230541 extends FilterSequence {

  /** Construct the sequence. */
  public A230541() {
    super(1, new A000027(), n -> Functions.DIGIT_SORT_DESCENDING.z(Functions.SIGMA1.z(n)).equals(Functions.DIGIT_SORT_DESCENDING.z(Functions.ANTISIGMA1.z(n))));
  }
}
