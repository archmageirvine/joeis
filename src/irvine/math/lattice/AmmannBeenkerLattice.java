package irvine.math.lattice;

import java.util.ArrayList;
import java.util.List;

/**
 * Triangle and rhombus edges at the eightfold center of the Ammann-Beenker tiling.
 * @author Gregory Morse
 */
public class AmmannBeenkerLattice extends CyclotomicTilingLattice {

  private static final long ONE = 1;
  private static final long[] STEPS = steps();
  private final List<Tile> mSeed = new ArrayList<>();

  /** Construct the rooted tiling. */
  public AmmannBeenkerLattice() {
    super(STEPS, 8);
    long b = inflate(inflate(ONE));
    for (int k = 0; k < 4; ++k) {
      final long p = rotate(rotate(b));
      collect(2, new Tile(plus(b, p), b, 0));
      collect(2, new Tile(minus(b, p), b, 0));
      b = p;
    }
  }

  // The basis is 1,z,z^2,z^3 where z = exp(pi*i/4) and z^4 = -1.
  private static long rotate(final long p) {
    return pack(-coeff(p, 3), coeff(p, 0), coeff(p, 1), coeff(p, 2));
  }

  private static long minus(final long p, final long q) {
    return pack(coeff(p, 0) - coeff(q, 0), coeff(p, 1) - coeff(q, 1), coeff(p, 2) - coeff(q, 2), coeff(p, 3) - coeff(q, 3));
  }

  private static long radical(final long p) {
    // sqrt(2) = z-z^3.
    return pack(coeff(p, 1) - coeff(p, 3), coeff(p, 0) + coeff(p, 2), coeff(p, 1) + coeff(p, 3), coeff(p, 2) - coeff(p, 0));
  }

  private static long inflate(final long p) {
    return plus(radical(p), p);
  }

  private static long contract(final long p) {
    return minus(radical(p), p);
  }

  private static long half(final long p) {
    assert (p & 0x0001000100010001L) == 0;
    return pack(coeff(p, 0) / 2, coeff(p, 1) / 2, coeff(p, 2) / 2, coeff(p, 3) / 2);
  }

  private static long[] steps() {
    final long[] steps = new long[16];
    long p = ONE;
    for (int k = 0; k < 8; ++k) {
      steps[k] = p;
      steps[k + 8] = radical(p);
      p = rotate(p);
    }
    return steps;
  }

  @Override
  protected long real(final long p) {
    return UNIT * coeff(p, 0) + 707106781L * (coeff(p, 1) - coeff(p, 3));
  }

  @Override
  protected long imag(final long p) {
    return UNIT * coeff(p, 2) + 707106781L * (coeff(p, 1) + coeff(p, 3));
  }

  private static final class Tile {
    private final boolean mRhombus;
    private final long mA;
    private final long mB;
    private final long mC;
    private final long mD;

    private Tile(final long a, final long b, final long c) {
      mRhombus = false;
      mA = a;
      mB = b;
      mC = c;
      mD = a;
    }

    private Tile(final long a, final long b, final long c, final long d) {
      mRhombus = true;
      mA = a;
      mB = b;
      mC = c;
      mD = d;
    }

    private Tile inflated() {
      return mRhombus
          ? new Tile(inflate(mA), inflate(mB), inflate(mC), inflate(mD))
          : new Tile(inflate(mA), inflate(mB), inflate(mC));
    }

    private Tile[] triangle() {
      final long x = contract(minus(mA, mB));
      final long y = contract(minus(mC, mB));
      final long ab = plus(mB, x);
      final long bc = minus(mC, y);
      final long d = plus(mB, half(radical(plus(x, y))));
      final long p = plus(d, x);
      final long q = plus(d, y);
      return new Tile[] {new Tile(ab, p, mA), new Tile(q, d, p), new Tile(bc, d, mB), new Tile(p, ab, mB, d), new Tile(d, bc, mC, q)};
    }

    private Tile[] rhombus() {
      final long v = contract(minus(mB, mA));
      final long w = contract(minus(mD, mA));
      final long ba = plus(mA, v);
      final long da = plus(mA, w);
      final long bc = minus(mC, w);
      final long dc = minus(mC, v);
      final long e = plus(ba, w);
      final long f = minus(bc, v);
      return new Tile[] {new Tile(mA, ba, e, da), new Tile(mB, f, mD, e), new Tile(mC, dc, f, bc),
        new Tile(ba, e, mB), new Tile(bc, f, mB), new Tile(da, e, mD), new Tile(dc, f, mD)};
    }

    private Tile[] children() {
      return mRhombus ? rhombus() : triangle();
    }
  }

  private void collect(final int level, final Tile t) {
    if (t.mA == 0 || t.mB == 0 || t.mC == 0 || t.mD == 0) {
      if (level == 0) {
        mSeed.add(t);
      } else {
        for (final Tile child : t.children()) {
          collect(level - 1, child);
        }
      }
    }
  }

  private void visit(final Block block, final int level, final Tile t) {
    if (block.intersects(t.mA, t.mB, t.mC, t.mD)) {
      if (level == 0) {
        block.join(t.mA, t.mB);
        block.join(t.mB, t.mC);
        block.join(t.mC, t.mD);
        if (t.mRhombus) {
          block.join(t.mD, t.mA);
        }
      } else {
        for (final Tile child : t.children()) {
          visit(block, level - 1, child);
        }
      }
    }
  }

  @Override
  protected void build(final Block block, final long bound) {
    // The eight rhombi from the second subdivision recur after each further step.
    int level = 0;
    for (long span = ONE; real(span) < bound * UNIT; span = inflate(span)) {
      ++level;
    }
    for (final Tile seed : mSeed) {
      Tile t = seed;
      for (int k = 0; k < level; ++k) {
        t = t.inflated();
      }
      visit(block, level, t);
    }
  }
}
