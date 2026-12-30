package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.recur.CongruencePermutation;

/**
 * A371214 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt; 0, a(n-1) + a(n) is a multiple of n, and the least value not yet in the sequence appears as soon as possible.
 * @author Gregory Morse
 */
public class A371214 extends CongruencePermutation {

  /** Construct the sequence. */
  public A371214() {
    super(0);
  }

  @Override
  protected Z residue(final Z previous) {
    return previous.negate();
  }

  @Override
  protected Z bridge(final Z least) {
    return least.negate();
  }
}
