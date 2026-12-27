package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a002.A002110;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A090104 Decimal value of maximal digit of the n-th primorial when written in base n.
 * @author Gregory Morse
 */
public class A090104 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A090104() {
    super(1, new A002110().skip(1), (n, v) -> n == 1 ? Z.ONE : Functions.DIGIT_MAX.z(n, v));
  }
}
