package irvine.oeis.a000;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A000711 Number of partitions of n, with three kinds of 1,2,3 and 4 and two kinds of 5,6,7,...
 * @author Sean A. Irvine
 */
public class A000711 extends EulerTransform {

  private final int mLimit;

  protected A000711(final int limit) {
    super(0, 1);
    mLimit = limit;
  }

  /** Construct the sequence. */
  public A000711() {
    this(4);
  }

  @Override
  protected Z advance() {
    return mN <= mLimit ? Z.THREE : Z.TWO;
  }
}
