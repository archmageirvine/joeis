package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a090.A090252;
import irvine.util.array.DynamicArray;

/**
 * A355057 a(n) = product of prohibited prime factors of A090252(n).
 * @author Gregory Morse
 */
public class A355057 extends AbstractSequence {

  /** Construct the sequence. */
  public A355057() {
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
    final Z radical = Functions.RAD.z(value);
    mWindow.set(++mN, radical);
    mProduct = mProduct.multiply(radical);
    if ((mN & 1) == 0) {
      mProduct = mProduct.divide(mWindow.get(mN / 2));
      mWindow.set(mN / 2, null);
    }
    return result;
  }
}
