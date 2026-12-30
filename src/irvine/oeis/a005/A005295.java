package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A005295 Representation degeneracies for Neveu-Schwarz strings.
 * @author Gregory Morse
 */
public class A005295 extends MemoryFunctionInt2Sequence<Z> {

  private final int mSpin;
  private final boolean mRamond;
  private int mLevel;

  /**
   * Construct a string multiplicity sequence.
   * @param offset first index
   * @param spin spin less the ground state spin
   * @param level first oscillator level (in half units for Neveu-Schwarz)
   * @param ramond true for integer-moded fermions
   */
  protected A005295(final int offset, final int spin, final int level, final boolean ramond) {
    super(offset);
    mSpin = spin;
    mRamond = ramond;
    mLevel = level;
  }

  /** Construct the sequence. */
  public A005295() {
    this(0, 0, 0, false);
  }

  // Multiplicity of weight j at level n, by logarithmic differentiation.
  // For each weight +/-1 the bosonic factor is 1/(1-t), the fermionic factor 1+t,
  // with t = x^d z^(+/-1). In the Ramond sector the even powers cancel.
  @Override
  protected Z compute(final int n, final int j) {
    if (j > n) {
      return Z.ZERO;
    }
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int d = 1; d <= n; ++d) {
      for (int k = 1; k * d <= n; k += mRamond ? 2 : 1) {
        final int r = n - k * d;
        final int sign = (d & 1) == 1 && (k & 1) == 0 ? -1 : 1;
        sum = sum.add(get(r, Math.abs(j - k)).add(get(r, j + k)).multiply(d * sign));
      }
    }
    return (mRamond ? sum.multiply2() : sum).divide(n);
  }

  @Override
  public Z next() {
    // Subtract adjacent weights; the Ramond ground state spinor gives a two-step difference.
    final Z res = get(mLevel, mSpin).subtract(get(mLevel, mSpin + (mRamond ? 2 : 1)));
    mLevel += mRamond ? 1 : 2;
    return res;
  }
}
