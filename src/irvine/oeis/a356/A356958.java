package irvine.oeis.a356;

import java.util.stream.IntStream;

import irvine.oeis.PrimeIndexRows;

/**
 * A356958 Triangle read by rows: if n has weakly increasing prime indices (a,b,...,y,z) then row n is (b-a+1, ..., y-a+1, z-a+1).
 * @author Gregory Morse
 */
public class A356958 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A356958() {
    super(1, p -> IntStream.range(1, p.length).map(k -> p[p.length - 1 - k] - p[p.length - 1] + 1).toArray());
  }
}
