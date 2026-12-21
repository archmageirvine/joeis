package irvine.oeis.a098;

import java.util.function.BinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a097.A097883;

/**
 * A098376 Right edge T(n,0) of the triangle A097883.
 * @author Gregory Morse
 */
public class A098376 extends Sequence0 {

  private final A097883 mTriangle = new A097883();
  private final BinaryOperator<Z> mOp;
  private int mN;

  protected A098376(final BinaryOperator<Z> op) {
    mOp = op;
  }

  /** Construct the sequence. */
  public A098376() {
    this((x, y) -> x);
  }

  @Override
  public Z next() {
    Z res = mTriangle.next();
    for (int k = 0; k < mN; ++k) {
      res = mOp.apply(res, mTriangle.next());
    }
    ++mN;
    return res;
  }
}
