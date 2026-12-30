package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A058722 Number of simple matroids of rank 4 on n labeled points.
 * @author Gregory Morse
 */
public class A058722 extends AbstractSequence {

  private final A058720 mTriangle = new A058720();
  private int mN = 3;

  /** Construct the sequence. */
  public A058722() {
    super(4);
  }

  @Override
  public Z next() {
    return mTriangle.triangleElement(++mN, 4);
  }
}
