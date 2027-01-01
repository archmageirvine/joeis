package irvine.oeis.a296;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionSequence;

/**
 * A296560 Number of normal semistandard Young tableaux whose shape is the conjugate of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A296560 extends MemoryFunctionSequence<Z, Z> {

  private final boolean mStrict;
  private long mN = 0;

  /**
   * Construct the sequence.
   * @param strict restrict to squarefree divisors
   */
  protected A296560(final boolean strict) {
    super(1);
    mStrict = strict;
  }

  /** Construct the sequence. */
  public A296560() {
    this(false);
  }

  @Override
  protected Z compute(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.isOne()) {
        final FactorSequence fs = Jaguar.factor(d);
        if (!mStrict || fs.maxExponent() == 1) {
          Z k = n.divide(d);
          for (final Z p : fs.toZArray()) {
            if (!p.equals(Z.TWO)) {
              k = k.multiply(Functions.PREV_PRIME.z(p).pow(fs.getExponent(p)));
            }
          }
          sum = sum.add(get(k));
        }
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return get(Z.valueOf(++mN));
  }
}
