package irvine.oeis.a388;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A388651 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number that has at least one prime exponent in its prime factorization that equals a prime exponent in the prime factorization of a(n-1).
 * @author Gregory Morse
 */
public class A388651 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A388651() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    final FactorSequence fs = Jaguar.factor(k);
    int mask = 0;
    for (final Z p : fs.toZArray()) {
      mask |= 1 << fs.getExponent(p);
    }
    return mask;
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (value(k) & value(last)) != 0;
  }
}
