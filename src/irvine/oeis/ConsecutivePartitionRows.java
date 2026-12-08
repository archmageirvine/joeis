package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;

/**
 * Triangular tables derived from partitions into consecutive positive parts.
 * @author Gregory Morse
 */
public class ConsecutivePartitionRows extends Sequence1 {

  /** Entry or traversal for the row. */
  protected enum Mode {
    COUNT, SQUARE, START, ODD_START, PARTS, ODD_PARTS, ODD_REPEAT, BLOCK, GAP, MIRROR, PATH, DOUBLE_PATH,
    ODD_PATH, EVEN_PATH, ALT_INDICATOR, WIDTH_PATH, RECTANGLES, ALT_COUNT, ALT_SQUARE, COLUMN_SQUARE_SUM,
    COLUMN_GAP_SUM, VERTICAL_BARS, ANTIDIAGONAL_EDGES, GAP_INCREMENT, ACTIVE_COLUMNS, SIGNED_STARTS
  }

  /** Statistic of the cumulative consecutive-partition row. */
  public enum Statistic {
    /** Sum the squares of the cumulative counts. */
    SUM_SQUARES,
    /** Multiply the cumulative counts. */
    PRODUCT,
    /** Sum the powers of two indexed by the cumulative counts minus one. */
    SUM_POWERS,
    /** Multiply the primes indexed by the cumulative counts. */
    PRODUCT_PRIMES,
    /** Multiply the primes raised to the successive count differences. */
    PRIME_POWERS
  }

  private final Mode mMode;
  private final Sequence mLabels;
  private Z mN = Z.ZERO;
  private Z mK = Z.ONE;
  private Z mWidth = Z.ZERO;
  private Z mLength = Z.ZERO;

  /**
   * Construct the table with the natural row ordering.
   * @param mode entry type
   */
  protected ConsecutivePartitionRows(final Mode mode) {
    this(mode, new A000027());
  }

  /**
   * Construct the table with selected row indices.
   * @param mode entry type
   * @param labels row indices to use
   */
  protected ConsecutivePartitionRows(final Mode mode, final Sequence labels) {
    mMode = mode;
    mLabels = labels;
  }

  private static Z width(final Z n) {
    return Functions.SQRT.z(n.multiply(8).add(1)).subtract(1).divide2();
  }

  private static Z start(final Z k) {
    return k.multiply(k.add(1)).divide2();
  }

  /**
   * Number of length-k consecutive positive partitions of sizes at most n.
   * @param n maximum size
   * @param k number of parts
   * @return cumulative count
   */
  public static Z count(final Z n, final Z k) {
    final Z d = n.subtract(start(k));
    return d.signum() < 0 ? Z.ZERO : d.divide(k).add(1);
  }

  private static boolean occurs(final Z n, final Z k) {
    final Z d = n.subtract(start(k));
    return d.signum() >= 0 && d.mod(k).isZero();
  }

  /**
   * Difference between successive cumulative counts of lengths k and k+1.
   * @param n maximum size
   * @param k length
   * @return gap between cumulative counts
   */
  public static Z gap(final Z n, final Z k) {
    return count(n, k).subtract(count(n, k.add(1)));
  }

  /**
   * Whether the gaps in row n are nonincreasing.
   * @param n row
   * @return true for nonincreasing rows
   */
  public static boolean nonincreasing(final long n) {
    final Z row = Z.valueOf(n);
    final Z w = width(row);
    Z previous = row;
    for (Z k = Z.ONE; k.compareTo(w) <= 0; k = k.add(1)) {
      final Z value = gap(row, k);
      if (value.compareTo(previous) > 0) {
        return false;
      }
      previous = value;
    }
    return true;
  }

  /**
   * An aggregate of the consecutive-partition counts in a row.
   * @param n row
   * @param statistic aggregate
   * @return row statistic
   */
  public static Z aggregate(final long n, final Statistic statistic) {
    final Z row = Z.valueOf(n);
    final Z w = width(row);
    Z value = statistic == Statistic.SUM_SQUARES || statistic == Statistic.SUM_POWERS ? Z.ZERO : Z.ONE;
    for (Z k = Z.ONE; k.compareTo(w) <= 0; k = k.add(1)) {
      final Z c = count(row, k);
      switch (statistic) {
        case SUM_SQUARES:
          value = value.add(c.square());
          break;
        case SUM_POWERS:
          value = value.add(Z.ONE.shiftLeft(c.intValueExact() - 1));
          break;
        case PRODUCT_PRIMES:
          value = value.multiply(Functions.PRIME.z(c));
          break;
        case PRIME_POWERS:
          value = value.multiply(Functions.PRIME.z(k).pow(gap(row, k)));
          break;
        default:
          value = value.multiply(c);
          break;
      }
    }
    return value;
  }

  private Z mirror(final Z k) {
    return k.min(mWidth.multiply2().add(1).subtract(k));
  }

  private Z pathSize(final Z k) {
    return gap(mN, mirror(k));
  }

  private Z pathMeasure(final Z level, final boolean horizontalBars) {
    Z h = Z.ZERO;
    Z maximum = Z.ZERO;
    Z x = mN;
    long count = 0;
    final Z end = mWidth.multiply2();
    for (Z j = Z.ONE; j.compareTo(end) <= 0; j = j.add(1)) {
      final Z run = pathSize(j);
      if (j.isOdd()) {
        if (horizontalBars) {
          if (h.compareTo(level) < 0 && h.add(run).compareTo(level) >= 0) {
            return x;
          }
        } else if (h.compareTo(level) < 0 && h.add(run).compareTo(level) >= 0) {
          ++count;
        }
        h = h.add(run);
        maximum = maximum.max(h);
      } else {
        x = x.subtract(run);
        if (!horizontalBars) {
          h = h.subtract(run);
        }
      }
    }
    return level.isZero() ? maximum : Z.valueOf(count);
  }

  private Z alternating(final Z k, final int power) {
    Z sum = Z.ZERO;
    for (Z j = Z.ONE; j.compareTo(k) <= 0; j = j.add(1)) {
      final Z v = power == 0 ? (occurs(mN, j) ? Z.ONE : Z.ZERO) : count(mN, j).pow(power);
      sum = j.isOdd() ? sum.add(v) : sum.subtract(v);
    }
    return sum;
  }

  private Z columnSum(final Z k, final boolean squared) {
    final Z d = mN.subtract(start(k));
    if (d.signum() < 0) {
      return Z.ZERO;
    }
    final Z[] qr = d.divideAndRemainder(k);
    final Z full = qr[0].multiply(qr[0].add(1)).multiply(k);
    final Z partial = qr[1].add(1);
    return squared ? full.multiply(qr[0].multiply2().add(1)).divide(6).add(partial.multiply(qr[0].add(1).square()))
      : full.divide2().add(partial.multiply(qr[0].add(1)));
  }

  private Z value(final Z k) {
    switch (mMode) {
      case GAP:
        return gap(mN, k);
      case MIRROR:
        return gap(mN, mWidth.add(1).subtract(k));
      case PATH:
        return pathSize(k);
      case DOUBLE_PATH:
        return pathSize(k.subtract(1).mod(mWidth.multiply2()).add(1));
      case ODD_PATH:
        return pathSize(k.multiply2().subtract(1));
      case EVEN_PATH:
        return pathSize(k.multiply2());
      case START:
        return occurs(mN, k) ? count(mN, k) : Z.ZERO;
      case ODD_START:
        return occurs(mN, k) ? count(mN, k).multiply2().subtract(1) : Z.ZERO;
      case PARTS:
        return occurs(mN, k) ? k : Z.ZERO;
      case ODD_PARTS:
        return occurs(mN, k) ? (k.isOdd() ? k : mN.multiply2().divide(k)) : Z.ZERO;
      case ODD_REPEAT:
        return count(mN, k).multiply2().subtract(1);
      case BLOCK:
        return count(mN, k).add(mN.subtract(start(k)).mod(k));
      case ALT_INDICATOR:
        return alternating(k, 0);
      case WIDTH_PATH:
        return alternating(mirror(k), 0);
      case RECTANGLES:
        return alternating(mirror(k), 0).multiply(pathSize(k));
      case ALT_COUNT:
        return alternating(k, 1);
      case ALT_SQUARE:
        return alternating(k, 2);
      case SQUARE:
        return count(mN, k).square();
      case COLUMN_SQUARE_SUM:
        return columnSum(k, true);
      case COLUMN_GAP_SUM:
        return columnSum(k, false).subtract(columnSum(k.add(1), false));
      case VERTICAL_BARS:
        return pathMeasure(k, true);
      case ANTIDIAGONAL_EDGES:
        return pathMeasure(k, false);
      case GAP_INCREMENT:
        return gap(mN, k).subtract(gap(mN.subtract(1), k));
      case ACTIVE_COLUMNS:
        return k;
      case SIGNED_STARTS:
        final Z start = count(mN, k);
        return k.isOdd() ? start : start.negate();
      default:
        return count(mN, k);
    }
  }

  @Override
  public Z next() {
    while (true) {
      if (mK.compareTo(mLength) > 0) {
        mN = mLabels.next();
        mWidth = width(mN);
        switch (mMode) {
          case PATH:
          case WIDTH_PATH:
          case RECTANGLES:
            mLength = mWidth.multiply2();
            break;
          case DOUBLE_PATH:
            mLength = mWidth.multiply(4);
            break;
          case VERTICAL_BARS:
            mLength = mN;
            break;
          case ANTIDIAGONAL_EDGES:
            mLength = pathMeasure(Z.ZERO, false);
            break;
          default:
            mLength = mWidth;
            break;
        }
        mK = Z.ONE;
        if (mLength.isZero()) {
          continue;
        }
      }
      final Z k = mK;
      mK = mK.add(1);
      if ((mMode != Mode.ACTIVE_COLUMNS && mMode != Mode.SIGNED_STARTS) || occurs(mN, k)) {
        return value(k);
      }
    }
  }
}
