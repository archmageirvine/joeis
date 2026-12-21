package irvine.oeis.a368;

import irvine.math.z.PellIterator;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A368340 Take the solution to Pellian equation x^2 - 8*n*y^2 = 1 with smallest positive y and x &gt;= 0; sequence gives a(n) = x, or 1 if n is twice a positive square. A368339 gives values of y.
 * @author Gregory Morse
 */
public class A368340 extends LambdaSequence {

  private static Z term(final long n) {
    final Z d = Z.valueOf(n).multiply(8);
    return d.isSquare() ? Z.ONE : new PellIterator(d).next()[0];
  }

  /** Construct the sequence. */
  public A368340() {
    super(1, A368340::term);
  }
}
