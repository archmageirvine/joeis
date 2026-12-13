package irvine.math.lattice;

import java.util.ArrayList;
import java.util.List;

/**
 * Penrose rhombus edges obtained from the two Robinson triangle substitutions.
 * @author Gregory Morse
 */
public class PenroseLattice extends CyclotomicTilingLattice {

  // A point is in Z[z], z = exp(pi*i/5), with z^4 = z^3-z^2+z-1.
  private static final long ONE = 1;
  private static final long[] STEPS = steps();

  private final List<Triangle> mSeed = new ArrayList<>();

  /**
   * Construct one of the two rooted tilings.
   * @param sun true for the sun root, false for the star root
   */
  public PenroseLattice(final boolean sun) {
    super(STEPS, 10);
    final int phase = sun ? 3 : 4;
    long ray = ONE;
    for (int k = 0; k < phase; ++k) {
      ray = inflate(ray);
    }
    for (int k = 0; k < 10; ++k) {
      final long next = rotate(ray);
      collect(phase, k % 2 == 0 ? new Triangle(false, 0, next, ray) : new Triangle(false, 0, ray, next));
      ray = next;
    }
  }

  private static long rotate(final long p) {
    final int d = coeff(p, 3);
    return pack(-d, coeff(p, 0) + d, coeff(p, 1) - d, coeff(p, 2) + d);
  }

  private static long inflate(final long p) {
    // Multiplication by phi = z + z^(-1).
    final int ab = coeff(p, 0) + coeff(p, 1);
    final int cd = coeff(p, 2) + coeff(p, 3);
    return pack(ab - coeff(p, 3), cd, ab, cd - coeff(p, 0));
  }

  private static long between(final long p, final long q) {
    // p + (phi-1)(q-p), since phi-1 = 1/phi.
    final int a = coeff(q, 0) - coeff(p, 0);
    final int b = coeff(q, 1) - coeff(p, 1);
    final int c = coeff(q, 2) - coeff(p, 2);
    final int d = coeff(q, 3) - coeff(p, 3);
    return pack(coeff(p, 0) + b - d, coeff(p, 1) + c + d - b,
      coeff(p, 2) + a + b - c, coeff(p, 3) + c - a);
  }

  private static long[] steps() {
    final long[] steps = new long[20];
    steps[0] = ONE;
    for (int k = 1; k < 10; ++k) {
      steps[k] = rotate(steps[k - 1]);
    }
    for (int k = 0; k < 10; ++k) {
      steps[k + 10] = between(0, steps[k]);
    }
    return steps;
  }

  @Override
  protected long real(final long p) {
    return UNIT * coeff(p, 0) + 809016994L * coeff(p, 1) + 309016994L * (coeff(p, 2) - coeff(p, 3));
  }

  @Override
  protected long imag(final long p) {
    return 587785252L * coeff(p, 1) + 951056516L * (coeff(p, 2) + coeff(p, 3));
  }

  private static final class Triangle {
    private final boolean mBlue;
    private final long mA;
    private final long mB;
    private final long mC;

    private Triangle(final boolean blue, final long a, final long b, final long c) {
      mBlue = blue;
      mA = a;
      mB = b;
      mC = c;
    }

    private Triangle inflateByPeriod() {
      return new Triangle(mBlue, inflateFour(mA), inflateFour(mB), inflateFour(mC));
    }

    private Triangle[] children() {
      if (mBlue) {
        final long q = between(mB, mA);
        final long r = between(mB, mC);
        return new Triangle[] {new Triangle(true, q, r, mB), new Triangle(false, r, q, mA), new Triangle(true, r, mC, mA)};
      }
      final long p = between(mA, mB);
      return new Triangle[] {new Triangle(false, mC, p, mB), new Triangle(true, p, mC, mA)};
    }
  }

  private static long inflateFour(final long p) {
    return inflate(inflate(inflate(inflate(p))));
  }

  private void collect(final int level, final Triangle t) {
    if (t.mA == 0 || t.mB == 0 || t.mC == 0) {
      if (level == 0) {
        mSeed.add(t);
      } else {
        for (final Triangle child : t.children()) {
          collect(level - 1, child);
        }
      }
    }
  }

  private void visit(final Block block, final int level, final Triangle t) {
    if (block.intersects(t.mA, t.mB, t.mC, t.mC)) {
      if (level == 0) {
        block.join(t.mA, t.mB);
        block.join(t.mA, t.mC);
      } else {
        for (final Triangle child : t.children()) {
          visit(block, level - 1, child);
        }
      }
    }
  }

  @Override
  protected void build(final Block block, final long bound) {
    // Every oriented seed triangle recurs after four inflations/refinements.
    int level = 0;
    for (long span = ONE; real(span) < bound * UNIT; span = inflateFour(span)) {
      level += 4;
    }
    for (final Triangle seed : mSeed) {
      Triangle t = seed;
      for (int k = 0; k < level; k += 4) {
        t = t.inflateByPeriod();
      }
      visit(block, level, t);
    }
  }
}
