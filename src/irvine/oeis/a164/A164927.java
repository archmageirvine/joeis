package irvine.oeis.a164;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A164927 Sum of the odd prime divisors of numbers with all odd prime divisors of the form 4k+1.
 * @author Gregory Morse
 */
public class A164927 extends Sequence1 {

  private final int mMod;
  private final int mResidue;
  private long mN = 2;

  protected A164927(final int mod, final int residue) {
    mMod = mod;
    mResidue = residue;
  }

  /** Construct the sequence. */
  public A164927() {
    this(4, 1);
  }

  @Override
  public Z next() {
    while (true) {
      Z sum = Z.ZERO;
      for (final Z p : Jaguar.factor(++mN).toZArray()) {
        if (p.isOdd()) {
          if (p.mod(mMod) != mResidue) {
            sum = Z.ZERO;
            break;
          }
          sum = sum.add(p);
        }
      }
      if (!sum.isZero()) {
        return sum;
      }
    }
  }
}
