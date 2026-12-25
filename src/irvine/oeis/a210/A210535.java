package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A210535 Second inverse function (numbers of columns) for pairing function A209293.
 * @author Gregory Morse
 */
public class A210535 extends LambdaSequence {

  /** Construct the sequence. */
  public A210535() {
    super(1, A210535::column);
  }

  private static Z column(final long n) {
    final Z v = Z.valueOf(n);
    final Z t = v.multiply(8).subtract(7).sqrt().subtract(1).divide2();
    final Z i = v.subtract(t.multiply(t.add(1)).divide2());
    return i.multiply2().subtract(i.multiply2().add(1).divide(t.add(3)).multiply(i.multiply(4).subtract(t.multiply2()).subtract(3)));
  }
}
