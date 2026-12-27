package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A296806 Take a prime, convert it to base 2, remove its most significant digit and its least significant digit and convert it back to base 10. Sequence lists primes that generate another prime by this process.
 * @author Gregory Morse
 */
public class A296806 extends FilterSequence {

  /** Construct the sequence. */
  public A296806() {
    super(1, new A000040(), p -> {
      final String bits = p.toString(2);
      return bits.length() > 2 && new Z(bits.substring(1, bits.length() - 1), 2).isPrime();
    });
  }
}
