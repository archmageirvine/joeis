package irvine.oeis.transform;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.ReaderSequence;
import irvine.oeis.Sequence;

/**
 * DHK transform.
 * @author Sean A. Irvine
 */
public class DhkTransformSequence extends AbstractSequence {

  private static final int DEFOFF = 1;
  private static final class Transform {
    private final List<Q> mA = new ArrayList<>();
    private final List<Q> mLog = new ArrayList<>();
    private final List<Q> mReflections = new ArrayList<>();

    private Transform() {
      mA.add(Q.ZERO);
      mLog.add(Q.ZERO);
      mReflections.add(Q.ZERO);
    }

    private Q append(final Q term) {
      final int n = mA.size();
      mA.add(term);
      // L = x*A'/(1-A), R = (1+A)^2/(1-A(x^2))-1.
      Q log = term.multiply(n);
      Q square = Q.ZERO;
      for (int k = 1; k < n; ++k) {
        log = log.add(mA.get(k).multiply(mLog.get(n - k)));
        square = square.add(mA.get(k).multiply(mA.get(n - k)));
      }
      mLog.add(log);
      final Q even = (n & 1) == 0 ? mA.get(n / 2) : Q.ZERO;
      Q reflection = term.multiply(2).add(square).add(even);
      for (int k = 1; 2 * k < n; ++k) {
        reflection = reflection.add(mA.get(k).multiply(mReflections.get(n - 2 * k)));
      }
      mReflections.add(reflection);
      Q sum = square.subtract(even);
      for (int d = 1; d <= n; ++d) {
        if (n % d == 0) {
          final int mu = Functions.MOBIUS.i(d);
          if (mu != 0) {
            sum = sum.signedAdd(mu == 1, mLog.get(n / d).divide(n).subtract(mReflections.get(n / d).divide(2)));
          }
        }
      }
      return term.add(sum.divide(2));
    }
  }

  /**
   * Compute the DHK transform of the given polynomial.
   * @param p polynomial
   * @param n maximum degree
   * @return DHK transform
   */
  public static Polynomial<Q> dhk(final Polynomial<Q> p, final int n) {
    final Transform transform = new Transform();
    final Polynomial<Q> result = Polynomial.create(Q.ZERO);
    for (int k = 1; k <= n; ++k) {
      result.add(transform.append(p.coeff(k)));
    }
    return result;
  }

  private final Sequence mSeq;
  private final Transform mTransform = new Transform();
  private Q mNext;
  private int mN = -1;

  /**
   * Construct a new DHK transform sequence.
   * @param offset first index of target sequence
   * @param seq underlying sequence.
   */
  public DhkTransformSequence(final int offset, final Sequence seq) {
    super(offset);
    mSeq = seq;
    mNext = new Q(mSeq.next());
  }

  /**
   * Construct a new DHK transform sequence.
   * @param seq underlying sequence.
   */
  public DhkTransformSequence(final Sequence seq) {
    this(DEFOFF, seq);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Q term = mNext;
    mNext = new Q(mSeq.next());
    return mTransform.append(term).toZ();
  }

  /**
   * Apply the Euler transform to the sequence supplied on standard input.
   * @param args ignored
   * @throws IOException if an I/O error occurs.
   */
  public static void main(final String[] args) throws IOException {
    try (final BufferedReader r = new BufferedReader(new InputStreamReader(System.in))) {
      final DhkTransformSequence seq = new DhkTransformSequence(new ReaderSequence(r));
      Z a;
      while ((a = seq.next()) != null) {
        System.out.println(a);
      }
    }
  }
}
