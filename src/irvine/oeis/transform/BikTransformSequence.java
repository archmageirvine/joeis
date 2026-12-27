package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence;

/**
 * A sequence comprising the reversible, indistinct, unlabeled transform.
 * @author Sean A. Irvine
 */
public class BikTransformSequence extends AbstractSequence {

  private static final int DEFOFF = 1;
  private final Sequence mSeq;
  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mWords = new ArrayList<>();

  /**
   * Creates a new reversible, indistinct, unlabeled transform.
   * @param offset first index of target sequence
   * @param seq underlying sequence
   * @param skip number of terms to skip
   */
  public BikTransformSequence(final int offset, final Sequence seq, final int skip) {
    super(offset);
    mSeq = seq;
    for (int k = 0; k < skip; ++k) {
      seq.next();
    }
  }

  /**
   * Creates a new reversible, indistinct, unlabeled transform.
   * @param seq underlying sequence
   * @param skip number of terms to skip
   */
  public BikTransformSequence(final Sequence seq, final int skip) {
    this(DEFOFF, seq, skip);
  }

  /**
   * Compute the BIK transform of a polynomial.
   * @param seq sequence
   * @return BIK transform
   */
  public static Polynomial<Z> bik(final Polynomial<Z> seq) {
    final BikTransformSequence transform = new BikTransformSequence(0, new FiniteSequence(seq), 1);
    final Polynomial<Z> res = Polynomial.create(new long[0]);
    for (int k = 0; k <= seq.degree(); ++k) {
      res.add(transform.next());
    }
    return res;
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ZERO);
      mWords.add(Z.ONE);
      return Z.ONE;
    }
    final Z an = mSeq.next();
    if (an == null) {
      return null;
    }
    mA.add(an);
    // W = 1/(1-A) counts all words, (1+A(x))*W(x^2) the palindromes.
    Z words = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      words = words.add(mA.get(k).multiply(mWords.get(n - k)));
    }
    mWords.add(words);
    Z palindromes = (n & 1) == 0 ? mWords.get(n / 2) : Z.ZERO;
    for (int k = 0; 2 * k < n; ++k) {
      palindromes = palindromes.add(mA.get(n - 2 * k).multiply(mWords.get(k)));
    }
    return words.add(palindromes).divide2();
  }
}
