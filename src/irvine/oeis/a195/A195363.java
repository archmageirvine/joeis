package irvine.oeis.a195;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A195363 Six-digit exclusionary cubes: 6-digit numbers whose cubes comprise digits none of which appears in the number itself.
 * @author Georg Fischer
 */
public class A195363 extends FiniteSequence {

  /** Construct the sequence. */
  public A195363() {
    super(1, FINITE, new Z[0]);
    for (long n = 100000; n < 1000000; ++n) {
      if ((Functions.SYNDROME.i(n) & Functions.SYNDROME.i(n * n * n)) == 0) {
        add(Z.valueOf(n));
      }
    }
  }
}
