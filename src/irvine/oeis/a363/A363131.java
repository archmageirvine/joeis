package irvine.oeis.a363;

import irvine.factor.util.FactorSequence;
import irvine.oeis.a362.A362613;

/**
 * A363131 Number of non-co-modes in the prime factorization of n.
 * @author Gregory Morse
 */
public class A363131 extends A362613 {

  @Override
  protected int count(final FactorSequence fs) {
    return fs.omega() - super.count(fs);
  }
}
