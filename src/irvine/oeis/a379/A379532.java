package irvine.oeis.a379;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.recur.KSumUlam;

/**
 * A379532 Ulam numbers that are products of exactly four distinct primes (or tetraprimes).
 * @author Gregory Morse
 */
public class A379532 extends FilterSequence {

  /** Construct the sequence. */
  public A379532() {
    super(1, new KSumUlam(2), A379532::isTetraprime);
  }

  private static boolean isTetraprime(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    return fs.omega() == 4 && fs.isSquareFree();
  }
}
