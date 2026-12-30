package irvine.oeis.a094;

import java.util.HashMap;
import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A094758 Least k &lt;= n such that n*tau(k) = k*tau(n), where tau(n) is the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A094758 extends Sequence1 {

  private final HashMap<Q, Z> mFirst = new HashMap<>();
  private final Function<Z, Z> mFunction;
  private Z mN = Z.ZERO;

  /**
   * Construct the sequence.
   * @param function divisor function
   */
  protected A094758(final Function<Z, Z> function) {
    mFunction = function;
  }

  /** Construct the sequence. */
  public A094758() {
    this(n -> Functions.SIGMA0.z(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return mFirst.computeIfAbsent(new Q(mFunction.apply(mN), mN), k -> mN);
  }
}
