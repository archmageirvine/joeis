package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a350.A350618;
import irvine.oeis.a350.A350619;
import junit.framework.TestCase;

/**
 * Tests the Sisyphus prime blocks against direct trial division.
 * @author Gregory Morse
 */
public class SisyphusSequenceTest extends TestCase {

  private static int smallPrimeAfter(final int start) {
    int n = start;
    while (true) {
      ++n;
      int f = 2;
      while (f <= n / f && n % f != 0) {
        ++f;
      }
      if (f > n / f) {
        return n;
      }
    }
  }

  private void compareBlocks(final boolean advance, final boolean restart) {
    final Sequence seq = new SisyphusSequence(advance, restart);
    long value = 1;
    int divisor = 2;
    int prime = 1;
    assertEquals(Z.ONE, seq.next());
    for (int block = 0; block < 100; ++block) {
      prime = smallPrimeAfter(prime);
      value += prime;
      assertEquals(Z.valueOf(value), seq.next());
      if (value % divisor == 0) {
        do {
          value /= divisor;
          assertEquals(Z.valueOf(value), seq.next());
        } while (value % divisor == 0);
        if (advance) {
          divisor = smallPrimeAfter(divisor);
        }
        if (restart) {
          prime = 1;
        }
      }
    }
  }

  public void testPrimeBlocks() {
    compareBlocks(false, false);
    compareBlocks(true, false);
    compareBlocks(true, true);
  }

  public void testAdditionsAndRecords() {
    final Sequence full = new SisyphusSequence(false, false);
    final Sequence additions = new A350618();
    final Sequence records = new A350619();
    Z value = full.next();
    Z record = records.next();
    assertEquals(value, record);
    for (int k = 0; k < 1000; ++k) {
      while (value.isEven()) {
        value = full.next();
      }
      value = full.next();
      assertEquals(value, additions.next());
      if (value.compareTo(record) > 0) {
        record = records.next();
        assertEquals(value, record);
      }
    }
  }
}
