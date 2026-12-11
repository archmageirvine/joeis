package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;

/**
 * Decode binary path labels in a tree whose two child lists are separately indexed.
 * @author Gregory Morse
 */
public class BinaryTreeDecodingSequence extends CachedSequence {
  private final DirectSequence mEven;
  private final DirectSequence mOdd;

  /**
   * Construct the decoding sequence.
   * @param offset sequence offset
   * @param even child of parent p at index p+1
   * @param odd child of parent p at index p
   */
  protected BinaryTreeDecodingSequence(final int offset, final DirectSequence even, final DirectSequence odd) {
    super(offset);
    mEven = even;
    mOdd = odd;
  }

  @Override
  protected Z compute(final Z n) {
    if (n.compareTo(Z.ONE) <= 0) {
      return n;
    }
    final Z parent = a(n.divide2());
    return n.isEven() ? mEven.a(parent.add(1)) : mOdd.a(parent);
  }
}
