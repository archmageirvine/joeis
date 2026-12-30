package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.recur.CongruencePermutation;

/**
 * A371220 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, a(1) + ... + a(n) is a multiple of n, and the least value not yet in the sequence appears as soon as possible.
 * @author Gregory Morse
 */
public class A371220 extends CongruencePermutation {

  private Z mSum = Z.ZERO;

  /** Construct the sequence. */
  public A371220() {
    super(1);
  }

  @Override
  protected Z residue(final Z previous) {
    mSum = mSum.add(previous);
    return mSum.negate();
  }

  @Override
  protected Z bridge(final Z least) {
    return mSum.add(least).negate();
  }
}
