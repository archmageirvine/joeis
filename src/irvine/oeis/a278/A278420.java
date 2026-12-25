package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A278420 a(n) = (A278399(n)^2 + A278400(n)^2)/2.
 * @author Gregory Morse
 */
public class A278420 extends TupleTransformSequence {

  private static Z quotient(final Z n, final Z d) {
    final Z[] qr = n.divideAndRemainder(d);
    if (!qr[1].isZero()) {
      throw new ArithmeticException("Nonintegral quotient");
    }
    return qr[0];
  }

  /** Construct the sequence. */
  public A278420() {
    super(0, (n, s) -> quotient(s[0].square().add(s[1].square()), Z.valueOf(2)), "",
      new A278399(), new A278400());
  }
}
