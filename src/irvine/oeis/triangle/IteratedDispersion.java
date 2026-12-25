package irvine.oeis.triangle;

import java.util.function.UnaryOperator;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Dispersion by antidiagonals, evaluating each iterate without tabulating the intervening indices.
 * @author Gregory Morse
 */
public class IteratedDispersion extends Triangle {
  private final Sequence mSeeds;
  private final UnaryOperator<Z> mStep;
  private final boolean mTranspose;

  /**
   * Construct the array using the complement of the iteration map.
   * @param step increasing map of the positive integers with step(n) greater than n
   * @param transpose whether to exchange the two coordinates
   */
  protected IteratedDispersion(final UnaryOperator<Z> step, final boolean transpose) {
    super(1);
    mSeeds = seeds(step);
    mStep = step;
    mTranspose = transpose;
    hasRAM(false);
  }

  /**
   * Compute the increasing complement of the iteration map.
   * @param step increasing iteration map
   * @return row seeds
   */
  public static Sequence seeds(final UnaryOperator<Z> step) {
    return new ComplementSequence(1, Z.ONE, new Sequence1() {
      private Z mIndex = Z.ZERO;

      @Override
      public Z next() {
        mIndex = mIndex.add(1);
        return step.apply(mIndex);
      }
    });
  }

  /**
   * Binary prefix-sum step for the A255555 dispersion.
   * @param n positive integer
   * @return binary prefix sum at n+1
   */
  public static Z binaryStep(final Z n) {
    final Z x = n.add(1);
    return x.multiply2().subtract(x.bitCount());
  }

  /**
   * Append a zero digit to a primorial-base number.
   * @param n nonnegative integer
   * @return shifted number
   */
  public static Z primorialShift(final Z n) {
    final Fast prime = new Fast();
    Z value = Z.ZERO;
    Z p = Z.TWO;
    Z weight = p;
    Z k = n;
    while (!k.isZero()) {
      final Z[] qr = k.divideAndRemainder(p);
      value = value.add(qr[1].multiply(weight));
      k = qr[0];
      p = prime.nextPrime(p);
      weight = weight.multiply(p);
    }
    return value;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (mTranspose) {
      return k == 0 ? mSeeds.next() : mStep.apply(get(n - 1, k - 1));
    }
    return k == n ? mSeeds.next() : mStep.apply(get(n - 1, k));
  }
}
