package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001969;

/**
 * A091017 Nonpalindromic integers which have an even number of ones in binary and whose reverse does as well.
 * @author Gregory Morse
 */
public class A091017 extends FilterSequence {

  /** Construct the sequence. */
  public A091017() {
    super(1, new A001969(), n -> {
      final Z r = Functions.REVERSE.z(n);
      return !n.equals(r) && (r.bitCount() & 1) == 0;
    });
  }
}
