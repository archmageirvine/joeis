package irvine.oeis.a396;

import irvine.oeis.PrependSequence;
import irvine.oeis.a091.A091713;
import irvine.oeis.triangle.SeriesIterationArray;

/**
 * A396992 Square array A(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B^k(x), where B(x) is the g.f. of A091713.
 * @author Gregory Morse
 */
public class A396992 extends SeriesIterationArray {

  /** Construct the sequence. */
  public A396992() {
    super(new PrependSequence(new A091713(), 0));
  }
}
