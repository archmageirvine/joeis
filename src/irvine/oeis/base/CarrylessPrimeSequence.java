package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a058.A058943;
import irvine.oeis.a058.A058945;

/**
 * Enumerate carryless decimal primes of one type by the Chinese remainder theorem.
 * @author Gregory Morse
 */
public class CarrylessPrimeSequence extends Sequence1 {

  /** Polynomial components to use in the CRT construction. */
  protected enum Type {
    /** Irreducible modulo 5 and 1 modulo 2. */
    E,
    /** Irreducible modulo 2 and a nonzero constant modulo 5. */
    F,
    /** Irreducible modulo 5 and zero modulo 2. */
    EVEN,
    /** Both prime types. */
    BOTH
  }

  private static Z lift(final Type type, final String p, final int scalar) {
    final int last = p.length() - 1;
    final StringBuilder sb = new StringBuilder(p.length());
    for (int k = 0; k <= last; ++k) {
      final int c = p.charAt(k) - '0';
      final int b = type == Type.F ? c : k == last && type == Type.E ? 1 : 0;
      final int f = type == Type.F ? (k == last ? scalar : 0) : c * scalar % 5;
      sb.append(f + 5 * ((b ^ f) & 1));
    }
    return new Z(sb);
  }

  private static final class Source {
    private final Type mType;
    private final Sequence mPolynomials;
    private String mPolynomial;

    private Source(final Type type) {
      mType = type;
      mPolynomials = type == Type.F ? new A058943() : new A058945();
      mPolynomial = mPolynomials.next().toString();
    }

    private void add(final int length, final List<Z> block) {
      while (mPolynomial.length() == length) {
        // A nonzero scalar times a monic polynomial gives each
        // irreducible with the same monic associate exactly once.
        for (int c = 1; c < 5; ++c) {
          block.add(lift(mType, mPolynomial, c));
        }
        mPolynomial = mPolynomials.next().toString();
      }
    }
  }

  private final Source[] mSources;
  private Iterator<Z> mValues = Collections.emptyIterator();

  /**
   * Construct the sequence.
   * @param type components to use
   */
  protected CarrylessPrimeSequence(final Type type) {
    mSources = type == Type.BOTH ? new Source[] {new Source(Type.E), new Source(Type.F)} : new Source[] {new Source(type)};
  }

  @Override
  public Z next() {
    if (!mValues.hasNext()) {
      int length = Integer.MAX_VALUE;
      for (final Source source : mSources) {
        length = Math.min(length, source.mPolynomial.length());
      }
      final List<Z> block = new ArrayList<>();
      for (final Source source : mSources) {
        source.add(length, block);
      }
      Collections.sort(block);
      mValues = block.iterator();
    }
    return mValues.next();
  }
}
