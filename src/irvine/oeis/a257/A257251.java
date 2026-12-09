package irvine.oeis.a257;

import irvine.oeis.EratosthenesSieveArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A257251 Square array A(row,col) = A083221(row,col+1) - A083221(row,col): the first differences of each row of array constructed from the sieve of Eratosthenes.
 * array constructed from the sieve of Eratosthenes.
 * @author Gregory Morse
 */
public class A257251 extends LambdaArray {

  /** Construct the sequence. */
  public A257251() {
    this(new EratosthenesSieveArray());
  }

  private A257251(final EratosthenesSieveArray eratosthenes) {
    super(1, 1, 1, -1, (r, c) -> eratosthenes.a(r, c + 1).subtract(eratosthenes.a(r, c)));
  }
}
