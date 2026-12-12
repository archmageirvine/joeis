package irvine.oeis.a284;

import irvine.math.z.Z;

/**
 * A284581
 * @author Gregory Morse
 */
public class A284581 extends A284579 {

  /** Construct the sequence. */
  public A284581() {
    super(1, false);
  }

  @Override
  public Z next() {
    final Z prod = super.next();
    return mK.subtract(prod);
  }
}
