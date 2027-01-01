package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A154872 Numbers n such that smallest decimal digit of prime(n) is 1 and the largest digit of n is in {2, 3, 5, 7}.
 * @author Gregory Morse
 */
public class A154872 extends FilterSequence {

  /** Construct the sequence. */
  public A154872() {
    super(1, new A000027(), k -> Functions.DIGIT_MIN.i(Functions.PRIME.z(k)) == 1 && Functions.DIGIT_MAX.z(k).isProbablePrime());
  }
}
