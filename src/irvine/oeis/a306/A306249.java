package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A306249 Number of ways to write n as x*(2x-1) + y*(3y-1) + z*(4z-1) + w*(5w-1), where x,y,z are nonnegative integers and w is 0 or 1.
 * @author Gregory Morse
 */
public class A306249 extends SumRepresentationSequence {

  private final Z[] mLag = {Z.ZERO, Z.ZERO, Z.ZERO, Z.ZERO};
  private int mPos = 0;

  /** Construct the sequence. */
  public A306249() {
    super(0, Functions.HEXAGONAL::z, k -> k.multiply(k.multiply(3).subtract(1)), k -> k.multiply(k.multiply(4).subtract(1)));
  }

  @Override
  public Z next() {
    // The last summand is either 0 or 4.
    final Z t = super.next();
    final Z res = t.add(mLag[mPos]);
    mLag[mPos] = t;
    mPos = (mPos + 1) % mLag.length;
    return res;
  }
}
