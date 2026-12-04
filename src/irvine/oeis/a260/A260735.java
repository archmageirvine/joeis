package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.Sequence0;

/**
 * A260735 Iterates of A234742, starting from value a(0) = 455, with a(1) = A234742(a(0)), a(2) = A234742(a(1)), etc.
 * etc.
 * @author Gregory Morse
 */
public class A260735 extends Sequence0 {

  /** Construct the sequence. */
  public A260735() {
    super();
  }

  private Z mA = Z.valueOf(455);

  @Override
  public Z next() {
    final Z previous = mA;
    mA = BinaryPolynomialTransforms.ordinaryProduct(mA);
    return previous;
  }
}
