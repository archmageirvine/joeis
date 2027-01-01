package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A285510 Numbers k such that the average of the squarefree divisors of k is an integer.
 * @author Gregory Morse
 */
public class A285510 extends FilterSequence {

  /** Construct the sequence. */
  public A285510() {
    super(1, new A000027(), n -> {
      final Z r = Functions.RAD.z(n);
      return Functions.SIGMA.z(r).mod(Functions.TAU.z(r)).isZero();
    });
  }
}
