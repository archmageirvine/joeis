package irvine.oeis.a220;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000290;
import irvine.oeis.a001.A001105;

/**
 * A220586 Numbers n such that (the sum of the divisors of n) plus (the sum of the squares of the divisors of n) plus (the sum of the cubes of the divisors of n) is a prime number.
 * @author Gregory Morse
 */
public class A220586 extends FilterSequence {

  private static boolean accept(final Z n) {
    // The parity of the sum is the parity of the number of odd divisors.
    final FactorSequence fs = Jaguar.factor(n);
    return fs.sigma().add(fs.sigma(2)).add(fs.sigma(3)).isProbablePrime();
  }

  /** Construct the sequence. */
  public A220586() {
    super(1, new UnionSequence(new A000290().skip(1), new A001105().skip(1)), A220586::accept);
  }
}
