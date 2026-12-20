package irvine.oeis.a027;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A027594 Sequence satisfies T^2(a)=a, where T is defined below.
 * @author Sean A. Irvine
 */
public class A027594 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A027594(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A027594() {
    super(0);
  }

  private Polynomial<Z> mA = Polynomial.create(0, 1, 2, 3, 4);
  private int mN = 0;

  static Polynomial<Z> specialPartitionTransform(final Polynomial<Z> a, final int n) {
    return A027584.specialPartitionTransform(a, n, 5);
  }

  protected Z select(final Z a, final Z b) {
    return a;
  }

  @Override
  public Z next() {
    final Polynomial<Z> b = specialPartitionTransform(mA, mN + 1);
    if (++mN > mA.degree()) {
      mA = specialPartitionTransform(b, mN);
    }
    return select(mA.coeff(mN), b.coeff(mN));
  }
}
