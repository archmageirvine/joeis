package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A396567 Main diagonal of A396498.
 * @author Gregory Morse
 */
public class A396567 extends Sequence0 {

  private final A396498 mArray = new A396498();
  private int mN = -1;

  @Override
  public Z next() {
    return mArray.matrixElement(++mN, mN);
  }

  /** Construct the sequence. */
  public A396567() {
    super();
  }
}
