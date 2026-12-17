package irvine.oeis.a182;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.IntStream;

/**
 * A182907 Triangle read by rows: row n is the degree sequence (written in nondecreasing order) of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A182907 extends AbstractSequence {

  private final Function<MatulaTree, long[]> mRow;
  private long mN;
  private long[] mTerms = new long[0];
  private int mPosition = 0;

  protected A182907(final int offset, final Function<MatulaTree, long[]> row) {
    super(offset);
    mN = offset;
    mRow = row;
  }

  /** Construct the sequence. */
  public A182907() {
    this(1, t -> t.nodes().mapToLong(MatulaTree.Node::degree).sorted().toArray());
  }

  protected static long[] histogram(final int first, final IntStream values) {
    final int[] entries = values.toArray();
    final long[] counts = new long[Arrays.stream(entries).max().orElse(first) - first + 1];
    for (final int value : entries) {
      ++counts[value - first];
    }
    return counts;
  }

  @Override
  public Z next() {
    if (mPosition == mTerms.length) {
      mTerms = mRow.apply(new MatulaTree(mN++));
      mPosition = 0;
    }
    return Z.valueOf(mTerms[mPosition++]);
  }
}
