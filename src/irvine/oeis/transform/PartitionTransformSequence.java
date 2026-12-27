package irvine.oeis.transform;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.ReaderSequence;
import irvine.oeis.Sequence;

/**
 * A sequence comprising the partition transform of another sequence.
 * @author Sean A. Irvine
 */
public class PartitionTransformSequence extends AbstractSequence {

  // Include any number of copies of the part u.
  private static void include(final Z[] counts, final int u) {
    if (u == 0) {
      throw new ArithmeticException("Zero partition part");
    }
    for (int j = u; j < counts.length; ++j) {
      counts[j] = counts[j].add(counts[j - u]);
    }
  }

  private Sequence mSeq = null;
  protected final ArrayList<Integer> mTerms = new ArrayList<>();
  private int mN = 0;

  /**
   * Compute the partition transform of the given values.
   * @param c values
   * @param n maximum degree
   * @return partition transform
   */
  public static Polynomial<Z> partitionTransform(final Collection<Integer> c, final int n) {
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    int prev = -1;
    for (final int u : c) {
      if (u > prev) {
        include(counts, u);
        prev = u;
      }
    }
    return Polynomial.create(counts);
  }

  /**
   * Compute the partition transform of the given values.
   * @param c values
   * @param n maximum degree
   * @return partition transform
   */
  public static Polynomial<Z> partitionTransformZ(final Collection<Z> c, final int n) {
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    Z prev = Z.NEG_ONE;
    for (final Z u : c) {
      if (u.compareTo(prev) > 0) {
        if (u.compareTo(Z.valueOf(n)) <= 0) {
          include(counts, u.intValueExact());
        }
        prev = u;
      }
    }
    return Polynomial.create(counts);
  }

  /**
   * Creates a new partition transform sequence of the given sequence, skipping
   * the specified number of terms in advance.
   *
   * @param seq underlying sequence
   * @param skip number of terms to skip
   */
  public PartitionTransformSequence(final Sequence seq, final int skip) {
    super(seq.getOffset());
    mSeq = seq;
    for (int k = 0; k < skip; ++k) {
      seq.next();
    }
  }

  /**
   * Creates a new partition transform.
   */
  protected PartitionTransformSequence() {
    super(0);
  }

  /**
   * Set the underlying sequence.
   * @param seq sequence
   */
  public void setUnderlyingSequence(final Sequence seq) {
    mSeq = seq;
  }

  @Override
  public Z next() {
    ++mN;
    final Z next = mSeq.next();
    if (next != null) {
      mTerms.add(next.intValueExact());
    }
    return partitionTransform(mTerms, mN).coeff(mN);
  }

  /**
   * Apply the partition transform to the sequence supplied on standard input.
   * @param args number of terms to skip
   * @throws IOException if an I/O error occurs.
   */
  public static void main(final String[] args) throws IOException {
    final int skip = args.length > 0 ? Integer.parseInt(args[0]) : 0;
    try (final BufferedReader r = new BufferedReader(new InputStreamReader(System.in))) {
      final PartitionTransformSequence seq = new PartitionTransformSequence(new ReaderSequence(r), skip);
      Z a;
      while ((a = seq.next()) != null) {
        System.out.println(a);
      }
    }
  }
}
