package irvine.oeis;

/**
 * Halve a bisection of a permutation preserving parity.
 * @author Gregory Morse
 */
public class PermutationBisection extends CachedSequence {

  /**
   * Construct a bisection.
   * @param sequence underlying permutation
   * @param odd true for the odd bisection (incremented before halving)
   */
  protected PermutationBisection(final DirectSequence sequence, final boolean odd) {
    super(1, n -> (odd ? sequence.a(n.multiply2().subtract(1)).add(1) : sequence.a(n.multiply2())).divide2());
  }
}
