package irvine.oeis.a402;

import irvine.oeis.a350.A350487;

/**
 * A402605 Triangle read by rows: T(n,k) is the number of acyclic digraphs on n labeled vertices with k arcs, exactly one source and exactly one sink, for n &gt;= 1 and 0 &lt;= k &lt;= binomial(n,2).
 * @author Gregory Morse
 */
public class A402605 extends A350487 {

  /** Construct the sequence. */
  public A402605() {
    super(true);
  }
}
