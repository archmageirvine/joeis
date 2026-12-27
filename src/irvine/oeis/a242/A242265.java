package irvine.oeis.a242;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.base.DigitEdits;

/**
 * A242265 Primes that become composite numbers if the most significant digit is removed.
 * @author Gregory Morse
 */
public class A242265 extends FilterSequence {

  /** Construct the sequence. */
  public A242265() {
    super(1, new A000040(), p -> {
      final Z t = DigitEdits.dropFirst(p.toString());
      return t.compareTo(Z.ONE) > 0 && !t.isPrime();
    });
  }
}
