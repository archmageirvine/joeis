package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a196.A196020;

/**
 * A209246 Row sums of triangle A196020.
 * @author Gregory Morse
 */
public class A209246 extends Sequence1 {

  private final Sequence mTriangle;
  private Z mN = Z.ZERO;

  /**
   * Sum the rows of an array whose k-th column starts at row k*(k+1)/2.
   * @param triangle the input array
   */
  protected A209246(final Sequence triangle) {
    mTriangle = triangle;
  }

  /** Construct the sequence. */
  public A209246() {
    this(new A196020());
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    final long width = Functions.SQRT.z(mN.multiply(8).add(1)).subtract(1).divide2().longValueExact();
    Z sum = Z.ZERO;
    for (long k = 0; k < width; ++k) {
      sum = sum.add(mTriangle.next());
    }
    return sum;
  }
}
