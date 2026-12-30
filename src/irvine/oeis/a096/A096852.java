package irvine.oeis.a096;

import java.util.Set;

import irvine.math.z.Z;

/**
 * A096852 a(n) is the length of terminal cycle of the trajectory of f(x)=phi(sigma(x)) if started at 2^n.
 * @author Gregory Morse
 */
public class A096852 extends A096859 {

  /** Construct the sequence. */
  public A096852() {
    super(true);
  }

  @Override
  protected Z statistic(final Set<Z> values, final int tail) {
    return Z.valueOf(values.size() - tail);
  }
}
