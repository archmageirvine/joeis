package irvine.oeis.a096;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A096859 Function A062401(x) = phi(sigma(x)) = f(x) is iterated. Starting with n, a(n) is the count of distinct terms arising in trajectory; a(n)=t(n)+c(n)=t+c, where t=number of transient terms, c=number of recurrent terms (in the terminal cycle).
 * @author Gregory Morse
 */
public class A096859 extends AbstractSequence {

  private final boolean mPowers;
  private long mN;

  /** Construct the sequence. */
  public A096859() {
    this(false);
  }

  /**
   * Construct the sequence.
   * @param powers start from powers of two rather than successive positive integers
   */
  protected A096859(final boolean powers) {
    super(powers ? 0 : 1);
    mPowers = powers;
    mN = getOffset() - 1;
  }

  /**
   * Advance the iteration.
   * @param x current value
   * @return next value
   */
  protected Z step(final Z x) {
    return Functions.PHI.z(Functions.SIGMA1.z(x));
  }

  /**
   * Extract a statistic from the trajectory.
   * @param values distinct values reached
   * @param tail number of transient values
   * @return number of distinct values
   */
  protected Z statistic(final Set<Z> values, final int tail) {
    return Z.valueOf(values.size());
  }

  @Override
  public Z next() {
    ++mN;
    Z x = mPowers ? Z.ONE.shiftLeft(mN) : Z.valueOf(mN);
    final Map<Z, Integer> path = new HashMap<>();
    Integer first;
    while ((first = path.putIfAbsent(x, path.size())) == null) {
      x = step(x);
    }
    return statistic(path.keySet(), first);
  }
}
