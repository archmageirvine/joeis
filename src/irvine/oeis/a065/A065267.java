package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A065267 The siteswap sequence (the deltas p[i]-i, i in ]-inf,+inf[, folded from Z to N, mapping 0-&gt;1, 1-&gt;2, -1-&gt;3, 2-&gt;4, -2-&gt;5, etc.) for A065266.
 * @author Gregory Morse
 */
public class A065267 extends SimpleTransformSequence {

  // The positions 1, 2, 3, 4, 5, ... represent 0, 1, -1, 2, -2, ...
  private static Z unfold(final Z n) {
    return n.isOdd() ? n.divide2().negate() : n.divide2();
  }

  /**
   * Construct the siteswap differences of a folded permutation.
   * @param permutation permutation of the positive integers
   */
  protected A065267(final Sequence permutation) {
    super(1, permutation, (n, k) -> unfold(k).subtract(unfold(Z.valueOf(n))));
  }

  /** Construct the sequence. */
  public A065267() {
    this(new A065266());
  }
}
