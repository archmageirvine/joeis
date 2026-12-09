package irvine.oeis.a255;

import irvine.oeis.LudicSieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A255127 Ludic array: square array A(row,col), where row n lists the numbers removed at stage n in the sieve which produces Ludic numbers. Array is read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * produces Ludic numbers. Array is read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A255127 extends LambdaArray {

  /** Construct the sequence. */
  public A255127() {
    this(new LudicSieve());
  }

  private A255127(final LudicSieve sieve) {
    super(2, 1, 1, -1, sieve::a);
  }
}
