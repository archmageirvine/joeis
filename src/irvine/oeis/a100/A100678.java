package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A100678 Number of Egyptian fractions in the representation of n/(n+1) via the greedy algorithm.
 * @author Gregory Morse
 */
public class A100678 extends Sequence1 {

  private final boolean mLargest;
  private long mN = 0;

  protected A100678(final boolean largest) {
    mLargest = largest;
  }

  /** Construct the sequence. */
  public A100678() {
    this(false);
  }

  @Override
  public Z next() {
    Z num = Z.valueOf(++mN);
    Z den = num.add(1);
    long count = 0;
    while (true) {
      final Z d = den.add(num).subtract(1).divide(num);
      ++count;
      num = num.multiply(d).subtract(den);
      if (num.isZero()) {
        return mLargest ? d : Z.valueOf(count);
      }
      den = den.multiply(d);
      final Z g = num.gcd(den);
      num = num.divide(g);
      den = den.divide(g);
    }
  }
}
