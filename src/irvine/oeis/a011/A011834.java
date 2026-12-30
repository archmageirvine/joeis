package irvine.oeis.a011;

import irvine.math.z.Z;
import irvine.oeis.a007.A007695;

/**
 * A011834 f-vectors for 2-neighborly simplicial complexes on n+1 vertices.
 * @author Gregory Morse
 */
public class A011834 extends A007695 {

  private final int mNeighborliness;
  private long mN;

  protected A011834(final int neighborliness) {
    super(1);
    mNeighborliness = neighborliness;
    mN = neighborliness - 1;
  }

  /** Construct the sequence. */
  public A011834() {
    this(2);
  }

  @Override
  public Z next() {
    // All faces of size at most mNeighborliness must be present.
    return f(++mN, mN, mNeighborliness);
  }
}
