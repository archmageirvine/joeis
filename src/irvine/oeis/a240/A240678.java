package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A240678 Primes p such that p*10+k is prime for exactly one value of the digit k.
 * @author Gregory Morse
 */
public class A240678 extends PrimeFilterSequence {

  protected A240678(final int count) {
    super(1, p -> {
      final Z t = p.multiply(10);
      int c = 0;
      for (int d = 1; d <= 9; d += 2) {
        if (d != 5 && t.add(d).isProbablePrime()) {
          ++c;
        }
      }
      return c == count;
    });
  }

  /** Construct the sequence. */
  public A240678() {
    this(1);
  }
}
