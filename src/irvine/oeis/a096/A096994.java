package irvine.oeis.a096;

import java.util.Set;

import irvine.math.z.Z;

/**
 * A096994 Number of transient terms if f(x)=phi(sigma(x))=A062401 is iterated at initial value 2^n. Equilibrium terms are listed in A096852.
 * @author Gregory Morse
 */
public class A096994 extends A096859 {

  /** Construct the sequence. */
  public A096994() {
    super(true);
  }

  @Override
  protected Z statistic(final Set<Z> values, final int tail) {
    return Z.valueOf(tail);
  }
}
