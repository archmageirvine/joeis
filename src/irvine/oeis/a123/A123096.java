package irvine.oeis.a123;

import java.util.function.Predicate;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.FixedWindowSums;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A123096 Prime arithmetic mean of ten consecutive primes.
 * @author Gregory Morse
 */
public class A123096 extends FilterSequence {

  protected A123096(final Sequence seq, final int width, final Predicate<Z> predicate) {
    super(1, new SimpleTransformSequence(new FilterSequence(new FixedWindowSums(seq, width), s -> s.mod(width) == 0), s -> s.divide(width)), predicate);
  }

  private static Sequence primes() {
    final SegmentedPrimeIterator primes = new SegmentedPrimeIterator();
    return new Sequence1() {
      @Override
      public Z next() {
        return Z.valueOf(primes.nextPrime());
      }
    };
  }

  protected A123096(final int width) {
    this(primes(), width, PRIME);
  }

  /** Construct the sequence. */
  public A123096() {
    this(10);
  }
}
