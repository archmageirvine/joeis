package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a031.A031178;

/**
 * A165330 Result of repeatedly replacing a number with the sum of the cubes of its digits until a fixed point or cycle is reached.
 * @author Gregory Morse
 */
public class A165330 extends Sequence0 {

  private final boolean mLength;
  private long mN = -1;

  protected A165330(final boolean length) {
    mLength = length;
  }

  /** Construct the sequence. */
  public A165330() {
    this(false);
  }

  static long orbit(final long n, final boolean length) {
    long slow = n;
    long fast = n;
    do {
      slow = A031178.digitSumCubes(slow);
      fast = A031178.digitSumCubes(A031178.digitSumCubes(fast));
    } while (slow != fast);
    long steps = 0;
    for (slow = n; slow != fast; ++steps) {
      slow = A031178.digitSumCubes(slow);
      fast = A031178.digitSumCubes(fast);
    }
    return length ? steps : slow;
  }

  @Override
  public Z next() {
    return Z.valueOf(orbit(++mN, mLength));
  }
}
