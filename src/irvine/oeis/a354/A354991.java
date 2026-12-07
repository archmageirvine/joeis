package irvine.oeis.a354;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a344.A344005;
import irvine.oeis.memory.MemorySequence;

/**
 * A354991 Number of divisors d of n for which A344005(d) = A344005(n), where A344005(n) is the smallest positive integer m such that n divides m*(m+1).
 * @author Gregory Morse
 */
public class A354991 extends Sequence1 {

  private final MemorySequence mWitness;
  private int mN = 0;

  /** Construct the sequence. */
  public A354991() {
    this(new A344005());
  }

  /**
   * Count divisors with the same witness in another sequence.
   * @param seq underlying sequence, starting at index 1
   */
  protected A354991(final Sequence seq) {
    mWitness = MemorySequence.cachedSequence(seq);
  }

  /**
   * Obtain the witness at a positive index.
   * @param n index
   * @return the witness
   */
  protected Z witness(final int n) {
    return mWitness.a(n - 1);
  }

  /**
   * Compute the term for an index and its witness.
   * @param n index
   * @param value witness of n
   * @return the corresponding term
   */
  protected Z term(final int n, final Z value) {
    long count = 0;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (value.equals(witness(d.intValueExact()))) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }

  @Override
  public Z next() {
    ++mN;
    return term(mN, witness(mN));
  }
}
