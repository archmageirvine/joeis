package irvine.oeis.a376;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006881;

/**
 * A376352 Squarefree semiprimes k such that k+1 is the product of three distinct primes and k+2 is the product of four distinct primes.
 * @author Gregory Morse
 */
public class A376352 extends FilterSequence {

  /** Construct the sequence. */
  public A376352() {
    super(1, new A006881(), n -> {
      final FactorSequence fs = Jaguar.factor(n.add(1));
      if (fs.omega() != 3 || !fs.isSquareFree()) {
        return false;
      }
      final FactorSequence gs = Jaguar.factor(n.add(2));
      return gs.omega() == 4 && gs.isSquareFree();
    });
  }
}
