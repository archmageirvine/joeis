package irvine.oeis.a138;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A138311 a(1)=1. a(n) = smallest positive integer not occurring among the first n-1 terms of the sequence that is coprime to every (nonzero) exponent in the prime factorization of n.
 * @author Gregory Morse
 */
public class A138311 extends GreedyAdjacentSequence {

  protected A138311(final int second) {
    super(second);
  }

  /** Construct the sequence. */
  public A138311() {
    this(2);
  }

  @Override
  protected int statistic(final int k) {
    final FactorSequence fs = Jaguar.factor(k);
    int product = 1;
    for (final Z p : fs.toZArray()) {
      product *= fs.getExponent(p);
    }
    return product;
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(k, value(n)) == 1;
  }
}
