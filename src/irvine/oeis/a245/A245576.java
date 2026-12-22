package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A245576 Primes p such that p and p^2 lack the zero digit in their decimal expansions.
 * @author Gregory Morse
 */
public class A245576 extends FilterSequence {

  /** Construct the sequence. */
  public A245576() {
    super(1, new A000040(), n ->
      (Functions.DIGIT_MIN.z(10, n).compareTo(Z.valueOf(0)) > 0) && (Functions.DIGIT_MIN.z(10, n.pow(2))
        .compareTo(Z.valueOf(0)) > 0));
  }
}
