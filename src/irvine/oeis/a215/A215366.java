package irvine.oeis.a215;

import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A215366 Triangle T(n,k) read by rows in which n-th row lists in increasing order all partitions lambda of n encoded as Product_{i in lambda} prime(i); n&gt;=0, 1&lt;=k&lt;=A000041(n).
 * @author Gregory Morse
 */
public class A215366 extends AbstractSequence {

  private final TreeMap<Z, Z> mRow = new TreeMap<>();
  private int mN;

  /**
   * Construct the triangle.
   * @param offset first row
   */
  protected A215366(final int offset) {
    super(offset);
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A215366() {
    this(0);
  }

  /**
   * Compute the entry for a partition.
   * @param n row
   * @param p partition in decreasing order
   * @param h Heinz number
   * @return entry
   */
  protected Z entry(final int n, final int[] p, final Z h) {
    return h;
  }

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      final IntegerPartition partitions = new IntegerPartition(++mN);
      int[] p;
      while ((p = partitions.next()) != null) {
        Z h = Z.ONE;
        for (final int k : p) {
          h = h.multiply(Functions.PRIME.z(k));
        }
        mRow.put(h, entry(mN, p, h));
      }
    }
    return mRow.pollFirstEntry().getValue();
  }
}
