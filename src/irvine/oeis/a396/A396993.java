package irvine.oeis.a396;

import irvine.oeis.PrependSequence;
import irvine.oeis.a196.A196523;
import irvine.oeis.triangle.SeriesIterationArray;

/**
 * A396993 Square array A(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B^k(x), where B(x) is the g.f. of A196523.
 * @author Gregory Morse
 */
public class A396993 extends SeriesIterationArray {

  /** Construct the sequence. */
  public A396993() {
    super(new PrependSequence(new A196523(), 0));
  }
}
