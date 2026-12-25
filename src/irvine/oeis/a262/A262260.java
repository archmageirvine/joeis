package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.a001.A001316;
import irvine.oeis.a006.A006046;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A262260 Number of triangles formed by the positions of odd numbers in the first n rows of Pascal's triangle, also known as Tartaglia's triangle.
 * @author Gregory Morse
 */
public class A262260 extends TupleTransformSequence {

  private static Z quotient(final Z n, final Z d) {
    final Z[] qr = n.divideAndRemainder(d);
    if (!qr[1].isZero()) {
      throw new ArithmeticException("Nonintegral quotient");
    }
    return qr[0];
  }

  /** Construct the sequence. */
  public A262260() {
    super(0, (n, s) -> quotient(s[1].subtract(s[0]).add(1), Z.valueOf(2)), "",
      new A001316().skip(1), new A006046().skip(1));
  }
}
