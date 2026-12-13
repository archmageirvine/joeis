package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a166.A166404;
import irvine.oeis.a320.A320037;
import irvine.oeis.a320.A320038;
import irvine.oeis.a361.A361477;
import irvine.oeis.a361.A361478;
import irvine.oeis.a361.A361479;
import irvine.oeis.a361.A361480;
import junit.framework.TestCase;

/**
 * Verify row order and edits on literal small binary words.
 * @author Gregory Morse
 */
public class DigitRunEditsTest extends TestCase {

  private String[] blocks(final int n) {
    return Integer.toBinaryString(n).split("(?<=0)(?=1)|(?<=1)(?=0)");
  }

  private int[] sizes(final int n) {
    return Arrays.stream(blocks(n)).mapToInt(String::length).sorted().toArray();
  }

  public void testOrder() {
    final Sequence count = new A361477();
    final Sequence table = new A361478();
    final Sequence least = new A361479();
    final Sequence greatest = new A361480();
    assertEquals(Z.ONE, count.next());
    assertEquals(Z.ZERO, table.next());
    assertEquals(Z.ZERO, least.next());
    assertEquals(Z.ZERO, greatest.next());
    for (int n = 1; n < 128; ++n) {
      final int[] target = sizes(n);
      final int lower = Integer.highestOneBit(n);
      int total = 0;
      int first = 0;
      int last = 0;
      for (int k = lower; k < 2 * lower; ++k) {
        if (Arrays.equals(target, sizes(k))) {
          if (total++ == 0) {
            first = k;
          }
          last = k;
          assertEquals(Z.valueOf(k), table.next());
        }
      }
      assertEquals(Z.valueOf(total), count.next());
      assertEquals(Z.valueOf(first), least.next());
      assertEquals(Z.valueOf(last), greatest.next());
    }
  }

  public void testInsertions() {
    final Sequence append = new A320037();
    final Sequence prepend = new A320038();
    for (int n = 1; n < 80; ++n) {
      final StringBuilder right = new StringBuilder();
      final StringBuilder left = new StringBuilder();
      for (final String block : blocks(n)) {
        final char other = block.charAt(0) == '0' ? '1' : '0';
        right.append(block).append(other);
        left.append(other).append(block);
      }
      assertEquals(new Z(right.toString(), 2), append.next());
      assertEquals(new Z(left.toString(), 2), prepend.next());
    }
    final Sequence exchange = new A166404();
    final int[] values = new int[128];
    for (int j = 0; j < values.length; ++j) {
      values[j] = exchange.next().intValueExact();
    }
    for (int j = 0; j < values.length; ++j) {
      assertEquals(j, values[values[j]]);
    }
  }
}
