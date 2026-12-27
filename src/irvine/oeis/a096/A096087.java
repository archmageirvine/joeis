package irvine.oeis.a096;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A096087 Triangle read by rows: row n lists cubic remainders modulo n.
 * @author Gregory Morse
 */
public class A096087 extends AbstractSequence {

  private final int mPower;
  private final boolean mUnits;
  private final BitSet mResidues = new BitSet();
  private int mN = 1;
  private int mK = -1;

  /** Construct the sequence. */
  public A096087() {
    this(3, false);
  }

  /**
   * Construct the rows of distinct power residues.
   * @param power exponent
   * @param units restrict to units modulo the row number
   */
  protected A096087(final int power, final boolean units) {
    super(2);
    mPower = power;
    mUnits = units;
  }

  @Override
  public Z next() {
    if ((mK = mResidues.nextSetBit(mK + 1)) < 0) {
      ++mN;
      mResidues.clear();
      for (int j = 0; j < mN; ++j) {
        if (!mUnits || Functions.GCD.i(j, mN) == 1) {
          mResidues.set((int) Z.valueOf(j).pow(mPower).mod(mN));
        }
      }
      mK = mResidues.nextSetBit(0);
    }
    return Z.valueOf(mK);
  }
}
