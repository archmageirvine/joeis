package irvine.oeis.a257;

import irvine.oeis.EratosthenesSieveArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A257513 Square array A(row,col) = A083221(row+1,col) - A083221(row,col): the first differences of each column of array constructed from the sieve of Eratosthenes.
 * array constructed from the sieve of Eratosthenes.
 * @author Gregory Morse
 */
public class A257513 extends LambdaArray {

  /** Construct the sequence. */
  public A257513() {
    this(new EratosthenesSieveArray());
  }

  private A257513(final EratosthenesSieveArray eratosthenes) {
    super(1, 1, 1, -1, (r, c) -> eratosthenes.a(r + 1, c).subtract(eratosthenes.a(r, c)));
  }
}
