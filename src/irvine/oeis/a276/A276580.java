package irvine.oeis.a276;

import irvine.oeis.LudicSieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A276580 Square array A(n,k) = A276570(A255127(n,k)), numbers in Ludic array reduced by the first element of each row. Array is read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * row. Array is read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A276580 extends LambdaArray {

  /** Construct the sequence. */
  public A276580() {
    this(new LudicSieve());
  }

  private A276580(final LudicSieve sieve) {
    super(2, 1, 1, -1, (r, c) -> sieve.a(r, c).mod(sieve.pivot(r)));
  }
}
