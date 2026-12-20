package irvine.oeis.a360;
// manually 2026-06-16

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a089.A089064;
import irvine.oeis.gf.EgfSequence;

/**
 * A360067 a(n) = det(M) where M is an n X n matrix with M[i,j] = i^j*(i-j).
 * @author Georg Fischer
 */
public class A360067 extends EgfSequence {

  /** Construct the sequence. */
  public A360067() {
    super(0, new A089064().s());
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }

  @Override
  public Z a(final long n) {
    return Functions.SUPERFACTORIAL.z(n).multiply(super.a(n));
  }
}
