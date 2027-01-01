package irvine.oeis.a091;

import java.util.function.BinaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A091507 Product of the anti-divisors of n.
 * @author Gregory Morse
 */
public class A091507 extends AbstractSequence {

  private final BinaryOperator<Z> mOp;
  private Z mN = Z.TWO;

  /**
   * Construct the sequence.
   * @param op operation for combining anti-divisors
   */
  protected A091507(final BinaryOperator<Z> op) {
    super(3);
    mOp = op;
  }

  /** Construct the sequence. */
  public A091507() {
    this(Z::multiply);
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    Z result = Z.ONE;
    // Anti-divisors divide 2n or one of its neighbors, but not n.
    for (int k = -1; k <= 1; ++k) {
      for (final Z d : Jaguar.factor(mN.multiply2().add(k)).divisors()) {
        if (d.compareTo(mN) < 0 && !mN.mod(d).isZero()) {
          result = mOp.apply(result, d);
        }
      }
    }
    return result;
  }
}
