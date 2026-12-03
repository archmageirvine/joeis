package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests conflict masks spanning multiple low and high words.
 * @author Gregory Morse
 */
public class NonTouchingPlacementCounterTest extends TestCase {

  public void testWideConflictMasks() {
    final int[][] placements = {
      {0, 65}, {0, 126}, {1, 62}, {63, 128}, {65, 191}, {127, 203}, {193, 258}, {258, 261},
    };
    final Z[] occupied = new Z[placements.length];
    final Z[] halos = new Z[placements.length];
    final NonTouchingPlacementCounter counter = new NonTouchingPlacementCounter();
    for (int k = 0; k < placements.length; ++k) {
      Z footprint = Z.ZERO;
      Z halo = Z.ZERO;
      final int anchor = placements[k][0];
      for (final int cell : placements[k]) {
        footprint = footprint.setBit(cell);
        halo = halo.setBit(cell).setBit(cell + 1);
        if (cell > 0) {
          halo = halo.setBit(cell - 1);
        }
      }
      occupied[k] = footprint;
      halos[k] = halo;
      counter.add(anchor, footprint.shiftRight(anchor), halo.shiftRight(anchor));
    }
    int expected = 0;
    for (int subset = 0; subset < 1 << placements.length; ++subset) {
      Z blocked = Z.ZERO;
      boolean valid = true;
      for (int k = 0; k < placements.length; ++k) {
        if ((subset & 1 << k) != 0) {
          valid &= blocked.and(occupied[k]).isZero();
          blocked = blocked.or(halos[k]);
        }
      }
      if (valid) {
        ++expected;
      }
    }
    assertEquals(Z.valueOf(expected), counter.count());
  }
}
