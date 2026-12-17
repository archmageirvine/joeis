package irvine.oeis.a253;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a024.A024785;

/**
 * A253427 Number of left-truncatable n-digit primes with least significant digit 7.
 * @author Georg Fischer, Gregory Morse
 */
public class A253427 extends FiniteSequence {

  /** Construct the sequence. */
  public A253427() {
    super(1, FINITE, new Z[0]);
    final A024785 seq = new A024785();
    int digits = 1;
    long count = 0;
    for (Z k; (k = seq.next()) != null; ) {
      if (Functions.DIGIT_LENGTH.i(k) > digits) {
        add(Z.valueOf(count));
        ++digits;
        count = 0;
      }
      if (k.mod(10) == 7) {
        ++count;
      }
    }
    add(Z.valueOf(count));
  }
}
