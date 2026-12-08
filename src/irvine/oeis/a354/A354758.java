package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a090.A090252;
import irvine.util.array.DynamicArray;

/**
 * A354758 a(n) = Product_{k = ceiling(n/2)..n-1} A090252(k).
 * @author Gregory Morse
 */
public class A354758 extends AbstractSequence {

  /** Construct the sequence. */
  public A354758() {
    super(1);
  }

  private final Sequence mA = new A090252();
  private final DynamicArray<Z> mWindow = new DynamicArray<>();
  private int mN = 0;
  private Z mProduct = Z.ONE;
  @Override
  public Z next() {
    final Z result = mProduct;
    final Z value = mA.next();
    mWindow.set(++mN, value);
    mProduct = mProduct.multiply(value);
    if ((mN & 1) == 0) {
      mProduct = mProduct.divide(mWindow.get(mN / 2));
      mWindow.set(mN / 2, null);
    }
    return result;
  }
}
