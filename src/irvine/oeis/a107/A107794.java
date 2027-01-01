package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A107794 Numbers n such that both n plus its first digit and n minus its first digit are primes.
 * @author Gregory Morse
 */
public class A107794 extends FilterSequence {

  /** Construct the sequence. */
  public A107794() {
    super(1, new A000027(), k -> {
      final int d = Functions.LEADING_DIGIT.i(k);
      return k.add(d).isProbablePrime() && k.subtract(d).isProbablePrime();
    });
  }
}
