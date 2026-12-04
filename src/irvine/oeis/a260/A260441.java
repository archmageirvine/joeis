package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.Sequence0;

/**
 * A260441 Iterates of A234742, starting from value a(0) = 1361, with a(1) = A234742(a(0)), a(2) = A234742(a(1)), etc.
 * etc.
 * @author Gregory Morse
 */
public class A260441 extends Sequence0 {

  /** Construct the sequence. */
  public A260441() {
    super();
  }

  private Z mA = Z.valueOf(1361);

  @Override
  public Z next() {
    final Z previous = mA;
    mA = BinaryPolynomialTransforms.ordinaryProduct(mA);
    return previous;
  }
}
