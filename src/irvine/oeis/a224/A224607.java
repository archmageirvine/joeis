package irvine.oeis.a224;

import java.util.function.IntPredicate;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A224607 a(n) = A219331(n^2).
 * @author Gregory Morse
 */
public class A224607 extends LogarithmicDerivative {

  private int mN;

  protected A224607(final IntPredicate allowed) {
    super(-1, (n, sum) -> allowed.test(n) ? Z.NEG_ONE : Z.ZERO);
  }

  /** Construct the sequence. */
  public A224607() {
    this(Predicates.SQUARE::is);
  }

  @Override
  public Z next() {
    for (int k = 0; k < 2 * mN; ++k) {
      super.next();
    }
    ++mN;
    return super.next();
  }
}
