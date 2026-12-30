package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A125710 In the "3x+1" problem, let 0 denote a halving step and 1 denote an x-&gt;3x+1 step. Then a(n) is obtained by writing the sequence of steps needed to reach 1 from 2n+1 and reading it as a decimal number.
 * @author Gregory Morse
 */
public class A125710 extends LambdaSequence {

  /** Construct the sequence. */
  public A125710() {
    super(0, n -> encode(Z.valueOf(n).multiply2().add(1), true));
  }

  static Z encode(final Z start, final boolean odd) {
    Z x = start;
    Z value = Z.ZERO;
    // Include one trip around 1, 4, 2, 1 when starting at 1.
    do {
      value = value.multiply2().add(x.isOdd() == odd ? 1 : 0);
      x = Functions.COLLATZ.z(x);
    } while (!x.equals(Z.ONE));
    return value;
  }
}
