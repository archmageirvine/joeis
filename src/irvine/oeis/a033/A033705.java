package irvine.oeis.a033;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.Pair;

/**
 * A033705 Fancy primitive repdigit polygonal numbers (with multiplicity).
 * @author Gregory Morse
 */
public class A033705 extends Sequence1 {

  /** Output associated with a repdigit polygonal representation. */
  protected enum Output {
    VALUE, SIDES, INDEX, SIMPLE, FANCY
  }

  private final Output mOutput;
  private final Queue<Z> mPending = new ArrayDeque<>();
  private final Map<Pair<Integer, Z>, Boolean> mSimple = new HashMap<>();
  private Z mRepunit = Z.ZERO;

  protected A033705(final Output output) {
    mOutput = output;
  }

  /** Construct the sequence. */
  public A033705() {
    this(Output.VALUE);
  }

  private void search() {
    mRepunit = mRepunit.multiply(10).add(1);
    final Z[] divisors = Jaguar.factor(mRepunit).divisorsSorted();
    long count = 0;
    for (int d = 1; d <= 9; ++d) {
      final Z value = mRepunit.multiply(d);
      // Keith's test: n divides 2*value and 2*value/n = 2 (mod n-1).
      // Order ties by the factor supplied by 2d, then the repunit divisor.
      for (int f = 1; f <= 2 * d; ++f) {
        if (2 * d % f == 0) {
          for (final Z b : divisors) {
            final Z n = b.multiply(f);
            if (n.compareTo(value) > 0) {
              break;
            }
            if (n.isOne()) {
              continue;
            }
            final Z r = mRepunit.divide(b);
            if (f > 1 && !r.gcd(Z.valueOf(f)).isOne()) {
              continue; // Require b = gcd(n, repunit) for uniqueness.
            }
            final Z[] qr = r.multiply(2 * d / f).subtract(2).divideAndRemainder(n.subtract(1));
            if (qr[1].isZero()) {
              // The first representation at fixed (d,n) is primitive.
              // Its entire family is simple if n = 2 or k = 2.
              final boolean simple = Z.TWO.equals(n) || qr[0].isZero();
              final Boolean old = mSimple.putIfAbsent(new Pair<>(d, n), simple);
              if (mOutput == Output.SIMPLE || mOutput == Output.FANCY) {
                if ((old == null ? simple : old) == (mOutput == Output.SIMPLE)) {
                  ++count;
                }
              } else if (old == null && !simple) {
                mPending.add(mOutput == Output.VALUE ? value : mOutput == Output.INDEX ? n : qr[0].add(2));
              }
            }
          }
        }
      }
    }
    if (mOutput == Output.SIMPLE || mOutput == Output.FANCY) {
      mPending.add(Z.valueOf(count));
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      search();
    }
    return mPending.remove();
  }
}
