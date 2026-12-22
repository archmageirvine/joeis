package irvine.oeis;

import java.util.ArrayList;
import java.util.PriorityQueue;

import irvine.math.z.Z;
import irvine.oeis.a002.A002144;

/**
 * Hypotenuses with k representations when 2*k+1 is prime.
 * @author Gregory Morse
 */
public class PrimePowerHypotenuses extends Sequence1 {

  private static final class Branch implements Comparable<Branch> {
    private final Z mPower;
    private Z mValue;
    private int mPosition = 0;

    private Branch(final Z power) {
      mPower = power;
      mValue = power;
    }

    @Override
    public int compareTo(final Branch other) {
      return mValue.compareTo(other.mValue);
    }
  }

  private final A002144 mPrimes = new A002144();
  private final PythagoreanHypotenuses mNoTriangles = new PythagoreanHypotenuses(0);
  private final ArrayList<Z> mCofactors = new ArrayList<>();
  private final PriorityQueue<Branch> mQueue = new PriorityQueue<>();
  private final int mExponent;
  private Z mNextPower;

  /**
   * Construct the sequence for a prime target 2*k+1.
   * @param k number of representations, also the required prime exponent
   */
  protected PrimePowerHypotenuses(final int k) {
    mExponent = k;
    mNextPower = mPrimes.next().pow(k);
  }

  @Override
  public Z next() {
    // A prime local product forces exactly one prime of the form 4j+1.
    while (mQueue.isEmpty() || mNextPower.compareTo(mQueue.peek().mValue) <= 0) {
      mQueue.add(new Branch(mNextPower));
      mNextPower = mPrimes.next().pow(mExponent);
    }
    final Branch branch = mQueue.remove();
    final Z result = branch.mValue;
    ++branch.mPosition;
    while (mCofactors.size() <= branch.mPosition) {
      mCofactors.add(mNoTriangles.next());
    }
    branch.mValue = branch.mPower.multiply(mCofactors.get(branch.mPosition));
    mQueue.add(branch);
    return result;
  }
}
