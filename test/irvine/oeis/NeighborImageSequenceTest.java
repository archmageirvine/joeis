package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Tests the distinct images against direct enumeration on small boards.
 * @author Gregory Morse
 */
public class NeighborImageSequenceTest extends TestCase {

  public void testImages() {
    for (int target = -1; target <= 2; ++target) {
      final Sequence seq = new NeighborImageSequence(2, 3, Directions.VERTICAL, target);
      for (int height = 1; height <= 3; ++height) {
        final Set<Integer> images = new HashSet<>();
        final int cells = 2 * height;
        for (int k = 0; k < Math.pow(3, cells); ++k) {
          final int[] board = new int[cells];
          int v = k;
          for (int j = 0; j < cells; ++j) {
            board[j] = v % 3;
            v /= 3;
          }
          int image = 0;
          for (int j = 0; j < cells; ++j) {
            int equal = 0;
            int degree = 0;
            for (int i = 0; i < cells; ++i) {
              if (Math.abs(i / 2 - j / 2) + Math.abs(i % 2 - j % 2) == 1) {
                ++degree;
                if (board[i] == board[j]) {
                  ++equal;
                }
              }
            }
            if (target < 0 ? 2 * equal >= degree : equal == target) {
              image |= 1 << j;
            }
          }
          images.add(image);
        }
        assertEquals(images.size(), seq.next().intValueExact());
      }
    }
  }
}
