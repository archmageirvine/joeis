package irvine.oeis.a358;

import java.util.stream.IntStream;

import irvine.oeis.PrimeIndexRows;

/**
 * A358172 Triangle read by rows: if n has weakly increasing prime indices (a,b,...,y,z) then row n is (z-a+1, z-b+1, ..., z-y+1).
 * @author Gregory Morse
 */
public class A358172 extends PrimeIndexRows {

  static int[] row(final int[] p) {
    return IntStream.range(1, p.length).map(k -> p[0] - p[p.length - k] + 1).toArray();
  }

  /** Construct the sequence. */
  public A358172() {
    super(1, A358172::row);
  }
}
