package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003714;

/**
 * A280591 Fibbinary numbers n such that sigma(n) is also a Fibbinary number.
 * @author Gregory Morse
 */
public class A280591 extends FilterSequence {

  /** Construct the sequence. */
  public A280591() {
    super(1, new A003714().skip(1), n -> {
      final Z s = Functions.SIGMA1.z(n);
      return s.and(s.divide2()).isZero();
    });
  }
}
