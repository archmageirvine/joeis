package irvine.oeis.a396;

import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.SeriesIterationArray;
import irvine.oeis.triangle.SeriesIterationRoot;

/**
 * A396994 Square array A(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B^k(x), where B(x) is the g.f. of A378575.
 * @author Gregory Morse
 */
public class A396994 extends SeriesIterationArray {

  /** Construct the sequence. */
  public A396994() {
    super(new PrependSequence(new SeriesIterationRoot(5), 0));
  }
}
