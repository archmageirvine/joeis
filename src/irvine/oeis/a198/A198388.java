package irvine.oeis.a198;

import java.util.PriorityQueue;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A198388 Square root of first term of a triple of squares in arithmetic progression.
 * @author Gregory Morse
 */
public class A198388 extends Sequence1 {

  protected enum Term {
    FIRST, MIDDLE, LAST, POSITION
  }

  // A right triangle with legs a, b and hypotenuse c gives the three
  // roots |a-b|, c, a+b. The inverse takes the half-sum and half-difference.
  private static final class Triangle implements Comparable<Triangle> {
    private final Z mA;
    private final Z mB;
    private final Z mC;
    private final Z mScale;
    private final Z mFirst;
    private final Z mLast;

    private Triangle(final Z a, final Z b, final Z c, final Z scale) {
      mA = a;
      mB = b;
      mC = c;
      mScale = scale;
      mFirst = a.subtract(b).abs().multiply(scale);
      mLast = a.add(b).multiply(scale);
    }

    @Override
    public int compareTo(final Triangle other) {
      final int cmp = mLast.compareTo(other.mLast);
      return cmp == 0 ? mFirst.compareTo(other.mFirst) : cmp;
    }
  }

  private final PriorityQueue<Triangle> mQueue = new PriorityQueue<>();
  private final boolean mPrimitive;
  private final Term mTerm;
  private long mPosition;

  protected A198388(final boolean primitive, final Term term) {
    mPrimitive = primitive;
    mTerm = term;
    mQueue.add(new Triangle(Z.THREE, Z.FOUR, Z.FIVE, Z.ONE));
  }

  /** Construct the sequence. */
  public A198388() {
    this(false, Term.FIRST);
  }

  private void child(final Z a, final Z b, final Z c) {
    final Z t = a.add(b).add(c).multiply2();
    mQueue.add(new Triangle(t.subtract(a), t.subtract(b), t.add(c), Z.ONE));
  }

  @Override
  public Z next() {
    while (true) {
      final Triangle t = mQueue.remove();
      ++mPosition;
      // Each child in the Berggren tree has a strictly greater leg sum.
      if (t.mScale.isOne()) {
        child(t.mA, t.mB, t.mC);
        child(t.mA.negate(), t.mB, t.mC);
        child(t.mA, t.mB.negate(), t.mC);
      }
      if (!mPrimitive || mTerm == Term.POSITION) {
        mQueue.add(new Triangle(t.mA, t.mB, t.mC, t.mScale.add(1)));
      }
      switch (mTerm) {
        case FIRST:
          return t.mFirst;
        case MIDDLE:
          return t.mC.multiply(t.mScale);
        case LAST:
          return t.mLast;
        default:
          if (t.mScale.isOne()) {
            return Z.valueOf(mPosition);
          }
          break;
      }
    }
  }
}
