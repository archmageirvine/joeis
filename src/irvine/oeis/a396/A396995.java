package irvine.oeis.a396;

import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.SeriesIterationArray;
import irvine.oeis.triangle.SeriesIterationRoot;

/**
 * A396995 Square array A(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B^k(x), where B(x) is the g.f. of A378576.
 * @author Gregory Morse
 */
public class A396995 extends SeriesIterationArray {

  /** Construct the sequence. */
  public A396995() {
    super(new PrependSequence(new SeriesIterationRoot(6), 0));
  }
}
