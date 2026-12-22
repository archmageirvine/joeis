package irvine.oeis.a368;

import irvine.math.z.PellIterator;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A368339 Take the solution to Pellian equation x^2 - 8*n*y^2 = 1 with smallest positive y and x &gt;= 0; sequence gives a(n) = y, or 0 if n is twice a positive square. A368340 gives values of x.
 * @author Gregory Morse
 */
public class A368339 extends LambdaSequence {

  private static Z term(final long n) {
    final Z d = Z.valueOf(n).multiply(8);
    return d.isSquare() ? Z.ZERO : new PellIterator(d).next()[1];
  }

  /** Construct the sequence. */
  public A368339() {
    super(1, A368339::term);
  }
}
