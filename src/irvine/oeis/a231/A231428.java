package irvine.oeis.a231;

import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A231428 Sorted and encoded binary matrices representing equivalence relations.
 * @author Gregory Morse
 */
public class A231428 extends AbstractSequence {

  private final TreeMap<Z, Z> mRow = new TreeMap<>();
  private int mN = 0;

  /**
   * Construct the enumeration.
   * @param offset sequence offset
   */
  protected A231428(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A231428() {
    this(1);
  }

  /**
   * Map an equivalence relation to its term.
   * @param code upper triangle in binary
   * @param labels block labels in order of first appearance
   * @param blocks number of blocks
   * @return sequence term
   */
  protected Z value(final Z code, final int[] labels, final int blocks) {
    return code;
  }

  private void generate(final int[] labels, final int pos, final int blocks, final Z code) {
    if (pos == labels.length) {
      mRow.put(code, value(code, labels, blocks));
      return;
    }
    // A final singleton has already occurred at the preceding size.
    final int limit = pos == labels.length - 1 && pos > 0 ? blocks - 1 : blocks;
    for (int b = 0; b <= limit; ++b) {
      labels[pos] = b;
      Z next = code;
      for (int i = 0; i < pos; ++i) {
        if (labels[i] == b) {
          next = next.setBit(pos * (pos - 1) / 2 + i);
        }
      }
      generate(labels, pos + 1, Math.max(blocks, b + 1), next);
    }
  }

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      generate(new int[++mN], 0, 0, Z.ZERO);
    }
    return mRow.pollFirstEntry().getValue();
  }
}
