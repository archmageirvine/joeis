package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A108158 Triangular numbers whose 10's complements are squares.
 * @author Gregory Morse
 */
public class A108158 extends FilterSequence {

  /** Construct the sequence. */
  public A108158() {
    super(1, new A000217(), n -> !n.isZero() && Z.TEN.pow(Functions.DIGIT_LENGTH.i(n)).subtract(n).isSquare());
  }
}
