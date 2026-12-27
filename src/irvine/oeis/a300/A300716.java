package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.a101.A101296;
import irvine.oeis.a319.A319342;

/**
 * A300716 a(1) = 0; for n &gt; 1, a(n) = Product_{d|n, 1&lt;d&lt;n} prime(A101296(d)-1).
 * @author Gregory Morse
 */
public class A300716 extends A319342 {

  private boolean mFirst = true;

  /** Construct the sequence. */
  public A300716() {
    super(new A101296(), 1, true, false);
  }

  @Override
  public Z next() {
    final Z product = super.next();
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    return product;
  }
}
