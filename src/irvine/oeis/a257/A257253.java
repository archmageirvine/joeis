package irvine.oeis.a257;

import irvine.oeis.EratosthenesSieveArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A257253 Square array A(row,col) = (1/2) * (A083221(row,col+1) - A083221(row,col)): half of the first differences of each row of array constructed from the sieve of Eratosthenes.
 * of each row of array constructed from the sieve of Eratosthenes.
 * @author Gregory Morse
 */
public class A257253 extends LambdaArray {

  /** Construct the sequence. */
  public A257253() {
    this(new EratosthenesSieveArray());
  }

  private A257253(final EratosthenesSieveArray eratosthenes) {
    super(1, 1, 1, -1, (r, c) -> eratosthenes.a(r, c + 1).subtract(eratosthenes.a(r, c)).divide2());
  }
}
