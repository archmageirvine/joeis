package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.a059.A059692;

/**
 * A169999 Carryless product n X n in base 3.
 * @author Gregory Morse
 */
public class A169999 extends A059692 {

  private final int mBase;
  private long mK = -1;

  /** Construct the sequence. */
  public A169999() {
    this(3);
  }

  /**
   * Construct the carryless square in a given base.
   * @param base digit base
   */
  protected A169999(final int base) {
    mBase = base;
  }

  @Override
  public Z next() {
    return nimProduct(mBase, ++mK, mK);
  }
}
