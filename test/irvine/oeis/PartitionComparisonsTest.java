package irvine.oeis;

import junit.framework.TestCase;

/**
 * Check the empty partition, equality of quotients and higher differences.
 * @author Gregory Morse
 */
public class PartitionComparisonsTest extends TestCase {

  private void check(final Sequence seq, final int n, final int expected) {
    for (int i = 0; i < n; ++i) {
      seq.next();
    }
    assertEquals(expected, seq.next().intValueExact());
  }

  public void testComparisons() {
    check(new PartitionComparisons(false, c -> c == 0), 0, 1);
    // At 7, in addition to the one- and two-part partitions and all ones,
    // the geometric partition (4,2,1) has constant quotients.
    check(new PartitionComparisons(false, c -> c == 0), 7, 6);
    check(new PartitionComparisons(true), 7, 4);
    check(new PartitionComparisons(false, true), 7, 4);
    check(new PartitionComparisons(true, true), 7, 5);
  }
}
