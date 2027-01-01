package irvine.oeis.a330;

import java.util.function.LongPredicate;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A330401 Lexicographically earliest sequence of distinct positive terms with an associate sequence t such that t(0) = 0, and for any n &gt; 0, at least one of t(n-1) - a(n) or t(n-1) + a(n) is a palindrome; in case t(n-1) - a(n) is a palindrome, set t(n) = t(n-1) - a(n), otherwise set t(n) = t(n-1) + a(n).
 * @author Gregory Morse
 */
public class A330401 extends GreedyIndexedSequence {

  private final LongPredicate mTest;
  private long mT = 0;

  protected A330401(final LongPredicate test) {
    super(1, 1);
    mTest = test;
  }

  /** Construct the sequence. */
  public A330401() {
    this(v -> Predicates.PALINDROME.is(v));
  }

  long total() {
    return mT;
  }

  @Override
  protected boolean accept(final int n, final int k) {
    if (mT >= k && mTest.test(mT - k)) {
      mT -= k;
      return true;
    }
    if (mTest.test(Math.addExact(mT, k))) {
      mT += k;
      return true;
    }
    return false;
  }
}
