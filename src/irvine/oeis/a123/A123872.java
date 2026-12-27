package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A123872 Start with the seed a(0)=2. The minimum number, different from 1, that multiplied by 2 (seed) produces a number with 2 as its rightmost digit is a(1)=6. Then 6*2=12. Again, the minimum number that multiplied by 12 produces 12 as its rightmost digits is a(2)=26 (12*26=312). And so on.
 * @author Gregory Morse
 */
public class A123872 extends Sequence0 {

  private final Z mSeed;
  private Z mProduct = null;

  protected A123872(final long seed) {
    mSeed = Z.valueOf(seed);
  }

  /** Construct the sequence. */
  public A123872() {
    this(2);
  }

  @Override
  public Z next() {
    if (mProduct == null) {
      mProduct = mSeed;
      return mSeed;
    }
    // The least positive multiplier increment makes the product increment a multiple of 10^digits.
    final Z mod = Z.TEN.pow(Functions.DIGIT_LENGTH.l(mProduct));
    final Z t = mod.divide(mod.gcd(mProduct)).add(1);
    mProduct = mProduct.multiply(t);
    return t;
  }
}
