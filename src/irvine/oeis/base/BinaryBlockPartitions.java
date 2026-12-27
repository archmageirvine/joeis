package irvine.oeis.base;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Statistics of values obtained from consecutive blocks of a binary expansion.
 * @author Gregory Morse
 */
public class BinaryBlockPartitions extends LambdaSequence {

  /** Operation to perform on the block values. */
  protected enum Operation {
    SUM, PRODUCT, XOR, AND, OR, REVERSE
  }

  /** Statistic of the set of attainable values. */
  protected enum Statistic {
    COUNT, LEAST, GREATEST, LEAST_POWER, GREATEST_POWER
  }

  /**
   * Choose the operation and statistic.
   * @param offset sequence offset
   * @param operation operation on blocks
   * @param statistic statistic of the resulting set
   */
  protected BinaryBlockPartitions(final int offset, final Operation operation, final Statistic statistic) {
    super(offset, n -> Z.valueOf(evaluate(n, operation, statistic)));
  }

  private static long combine(final long prefix, final long block, final int width, final Operation operation) {
    switch (operation) {
      case SUM:
        return prefix + block;
      case PRODUCT:
        return prefix * block;
      case XOR:
        return prefix ^ block;
      case AND:
        return prefix & block;
      case OR:
        return prefix | block;
      default:
        return (prefix << width) | block;
    }
  }

  private static long reverseExtremum(final String bits, final boolean least) {
    final long[] best = new long[bits.length() + 1];
    for (int end = 1; end <= bits.length(); ++end) {
      long block = 0;
      long optimum = least ? Long.MAX_VALUE : 0;
      for (int start = end - 1; start >= 0; --start) {
        block = (block << 1) | (bits.charAt(start) - '0');
        final long candidate = (best[start] << (end - start)) | block;
        optimum = least ? Math.min(candidate, optimum) : Math.max(candidate, optimum);
      }
      best[end] = optimum;
    }
    return best[bits.length()];
  }

  private static Set<Long> values(final String bits, final Operation operation) {
    final List<Set<Long>> values = new ArrayList<>();
    values.add(Set.of(operation == Operation.PRODUCT ? 1L : operation == Operation.AND ? -1L : 0L));
    for (int end = 1; end <= bits.length(); ++end) {
      long block = 0;
      final Set<Long> row = new HashSet<>();
      for (int start = end - 1; start >= 0; --start) {
        final int bit = bits.charAt(start) - '0';
        block = operation == Operation.REVERSE ? (block << 1) | bit : block | ((long) bit << (end - 1 - start));
        for (final long prefix : values.get(start)) {
          row.add(combine(prefix, block, end - start, operation));
        }
      }
      values.add(row);
    }
    return values.get(bits.length());
  }

  private static long evaluate(final long n, final Operation operation, final Statistic statistic) {
    final String bits = Long.toBinaryString(n);
    if (statistic == Statistic.LEAST || statistic == Statistic.GREATEST) {
      return reverseExtremum(bits, statistic == Statistic.LEAST);
    }
    final Set<Long> attainable = values(bits, operation);
    if (statistic == Statistic.COUNT) {
      return attainable.size();
    }
    long least = Long.MAX_VALUE;
    long greatest = 0;
    for (final long value : attainable) {
      if (value > 0 && (value & (value - 1)) == 0) {
        least = Math.min(least, value);
        greatest = Math.max(greatest, value);
      }
    }
    if (greatest == 0) {
      throw new ArithmeticException("No attainable power of 2");
    }
    return statistic == Statistic.LEAST_POWER ? least : greatest;
  }
}
