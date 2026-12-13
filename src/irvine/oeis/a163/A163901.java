package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.HilbertCycles;
import irvine.oeis.Sequence0;

/**
 * A163901 The positions i where A163355(i) = i, that is, the fixed points of permutation A163355.
 * @author Gregory Morse
 */
public class A163901 extends Sequence0 {

  private final long mLength;
  private long mN = -1;

  /** Construct the sequence. */
  public A163901() {
    this(1);
  }

  /**
   * Construct the sequence of positions with the given orbit size.
   * @param length desired cycle length
   */
  protected A163901(final long length) {
    mLength = length;
  }

  @Override
  public Z next() {
    while (!HilbertCycles.hasLength(++mN, mLength)) {
      // Continue scanning.
    }
    return Z.valueOf(mN);
  }
}
