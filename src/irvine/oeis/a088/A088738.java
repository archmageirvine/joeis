package irvine.oeis.a088;

import java.util.function.BinaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002808;

/**
 * A088738 Sum of semiprime divisors of n-th composite number.
 * @author Gregory Morse
 */
public class A088738 extends Sequence1 {

  private final A002808 mSeq = new A002808();
  private final BinaryOperator<Z> mOp;

  protected A088738(final BinaryOperator<Z> op) {
    mOp = op;
  }

  @Override
  public Z next() {
    Z v = null;
    for (final Z d : Jaguar.factor(mSeq.next()).divisors()) {
      if (Predicates.SEMIPRIME.is(d)) {
        v = v == null ? d : mOp.apply(v, d);
      }
    }
    return v;
  }

  /** Construct the sequence. */
  public A088738() {
    this(Z::add);
  }
}
