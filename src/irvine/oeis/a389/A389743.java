package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.DistinctCompositionDifferences;
import irvine.oeis.a011.A011782;

/**
 * A389743 Number of integer compositions of n whose first differences are not all distinct.
 * @author Gregory Morse
 */
public class A389743 extends DistinctCompositionDifferences {

  private final A011782 mAll = new A011782();

  /** Construct the sequence. */
  public A389743() {
    super(0, Boundary.LINEAR, false, false);
  }

  @Override
  public Z next() {
    return mAll.next().subtract(super.next());
  }
}
