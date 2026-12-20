package irvine.oeis;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Maximum matchings of hexagonal benzenoids with alternating side lengths.
 * @author Gregory Morse
 */
public class BenzenoidMatchings extends Sequence0 {

  private final boolean mGrowSide;
  private int mSide;
  private int mExcess;

  /**
   * Construct the sequence.
   * @param side initial short side
   * @param excess initial difference between long and short sides
   * @param growSide increase the short side at fixed difference, otherwise increase the difference
   */
  protected BenzenoidMatchings(final int side, final int excess, final boolean growSide) {
    mSide = side;
    mExcess = excess;
    mGrowSide = growSide;
  }

  // In the triangular lattice the hexagon is a square of rhombic cells
  // with opposite corners cut off. Match every downward triangle to one
  // of its upward neighbors. The excess upward triangles remain unmatched.
  private Z count() {
    final int width = 2 * mSide + mExcess;
    Map<BigInteger, Z> states = Map.of(BigInteger.ZERO, Z.ONE);
    for (int x = 0; x < width; ++x) {
      for (int y = 0; y < width; ++y) {
        final int d = x + y;
        final boolean down = d >= mSide - 1 && d < width + mSide - 1;
        // Bits 0, 1 and width correspond to (x,y), (x,y+1) and (x+1,y).
        BigInteger choices = BigInteger.ZERO;
        if (down) {
          if (d >= mSide) {
            choices = choices.setBit(0);
          }
          if (y + 1 < width) {
            choices = choices.setBit(1);
          }
          if (x + 1 < width) {
            choices = choices.setBit(width);
          }
        }
        final Map<BigInteger, Z> next = new HashMap<>();
        for (final Map.Entry<BigInteger, Z> e : states.entrySet()) {
          final BigInteger used = e.getKey();
          if (down) {
            BigInteger available = choices.andNot(used);
            while (available.signum() != 0) {
              final int bit = available.getLowestSetBit();
              next.merge(used.setBit(bit).shiftRight(1), e.getValue(), Z::add);
              available = available.clearBit(bit);
            }
          } else {
            next.merge(used.shiftRight(1), e.getValue(), Z::add);
          }
        }
        states = next;
      }
    }
    return states.get(BigInteger.ZERO);
  }

  @Override
  public Z next() {
    final Z result = count();
    if (mGrowSide) {
      ++mSide;
    } else {
      ++mExcess;
    }
    return result;
  }
}
