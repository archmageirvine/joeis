package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.InversionSequencePatterns.Relation;
import junit.framework.TestCase;

/**
 * Check the consecutive inversion-sequence recurrences by direct enumeration.
 * @author Gregory Morse
 */
public class InversionAvoidanceTest extends TestCase {

  private interface Triple {
    boolean accepts(int a, int b, int c);
  }

  private int count(final int[] terms, final int position, final Triple rule) {
    if (position == terms.length) {
      return 1;
    }
    int total = 0;
    for (int v = 0; v <= position; ++v) {
      if (position < 2 || rule.accepts(terms[position - 2], terms[position - 1], v)) {
        terms[position] = v;
        total += count(terms, position + 1, rule);
      }
    }
    return total;
  }

  private void check(final Sequence seq, final Triple rule) {
    for (int n = 0; n < 9; ++n) {
      assertEquals("n=" + n, Z.valueOf(count(new int[n], 0, rule)), seq.next());
    }
  }

  public void testAllowedComparisons() {
    check(new InversionSequencePatterns(Relation.GREATER, Relation.NONE, Relation.LESS),
      (a, b, c) -> a > b && b < c || a < b && b > c);
    check(new InversionSequencePatterns(Relation.GREATER_EQUAL, Relation.ANY, Relation.LESS_EQUAL),
      (a, b, c) -> a >= b && b <= c || a <= b && b >= c);
    check(new InversionSequencePatterns(Relation.GREATER_EQUAL, Relation.GREATER_EQUAL, Relation.LESS),
      (a, b, c) -> a > b && b < c || a <= b && b >= c);
    check(new InversionSequencePatterns(Relation.GREATER, Relation.LESS_EQUAL, Relation.LESS_EQUAL),
      (a, b, c) -> a < b && b > c || a >= b && b <= c);
    check(new InversionSequencePatterns(Relation.GREATER, Relation.GREATER, Relation.LESS_EQUAL),
      (a, b, c) -> a > b && b <= c || a <= b && b > c);
  }

  public void testAvoidedComparisons() {
    check(new InversionSequencePatterns(Relation.NOT_EQUAL, Relation.GREATER),
      (a, b, c) -> !(a != b && b > c));
    check(new InversionSequencePatterns(Relation.LESS, Relation.LESS_EQUAL),
      (a, b, c) -> !(a < b && b <= c));
  }

  public void testConsecutivePatterns() {
    check(new ConsecutiveInversionSequence(ConsecutiveInversionSequence.Pattern.P102), (a, b, c) -> !(b < a && a < c));
    check(new ConsecutiveInversionSequence(ConsecutiveInversionSequence.Pattern.P201), (a, b, c) -> !(b < c && c < a));
    check(new ConsecutiveInversionSequence(ConsecutiveInversionSequence.Pattern.P010), (a, b, c) -> !(a == c && a < b));
    check(new ConsecutiveInversionSequence(ConsecutiveInversionSequence.Pattern.P101), (a, b, c) -> !(a == c && a > b));
  }
}
