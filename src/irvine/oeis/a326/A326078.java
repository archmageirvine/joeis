package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A326078 Number of subsets of {2..n} containing all of their integer quotients &gt; 1.
 * @author Gregory Morse
 */
public class A326078 extends AbstractSequence {

  protected enum Rule {
    QUOTIENT, PRODUCT, DISTINCT
  }

  protected enum One {
    EXCLUDED, OPTIONAL, REQUIRED
  }

  private final Rule mRule;
  private final One mOne;
  private int mN;

  protected A326078(final int offset, final Rule rule, final One one) {
    super(offset);
    mRule = rule;
    mOne = one;
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A326078() {
    this(0, Rule.QUOTIENT, One.EXCLUDED);
  }

  // Decide membership in increasing order. For quotient closure, jk
  // is forbidden if exactly one of j and k is present. For product
  // closure mark the products that must be included instead.
  private Z branch(final int k, final boolean[] chosen, final Z marked, final boolean take) {
    chosen[k] = take;
    Z next = marked;
    for (int j = 2; j <= mN / k; ++j) {
      final boolean force;
      switch (mRule) {
        case QUOTIENT:
          force = j < k && chosen[j] != take;
          break;
        case PRODUCT:
          force = take && j <= k && chosen[j];
          break;
        default:
          // j may itself be a product of distinct elements below k.
          // Only consult the marks from before k was selected.
          force = take && ((j < k && chosen[j]) || marked.testBit(j));
          break;
      }
      if (force) {
        next = next.setBit(j * k);
      }
    }
    return count(k + 1, chosen, next);
  }

  private Z count(final int k, final boolean[] chosen, final Z marked) {
    if (k > mN / 2) {
      // Larger numbers cannot be proper factors of any remaining number.
      return Z.ONE.shiftLeft(mN - k + 1 - marked.shiftRight(k).bitCount());
    }
    if (marked.testBit(k)) {
      return branch(k, chosen, marked, mRule != Rule.QUOTIENT);
    }
    return branch(k, chosen, marked, false).add(branch(k, chosen, marked, true));
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z t = count(2, new boolean[mN + 1], Z.ZERO);
    switch (mOne) {
      case OPTIONAL:
        return t.multiply2();
      case REQUIRED:
        return t.add(1); // The empty set is the only subset without 1.
      default:
        return t;
    }
  }
}
