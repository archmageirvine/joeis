package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A136468 Column 1 of triangle A136467 (scaled): a(n) = A136467(n+1,1)/2^n.
 * @author Gregory Morse
 */
public class A136468 extends TriangleSelector {

  private final int mColumn;
  private long mShift;

  protected A136468(final Sequence triangle, final int column) {
    super(0, triangle, 0, n -> new int[] {n + column, column});
    mColumn = column;
  }

  /** Construct the sequence. */
  public A136468() {
    this(new A136467(), 1);
  }

  @Override
  public Z next() {
    final Z t = super.next().shiftRight(mShift);
    mShift += mColumn;
    return t;
  }
}
