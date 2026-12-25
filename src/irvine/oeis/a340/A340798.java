package irvine.oeis.a340;

import irvine.oeis.triangle.OrderColoringGraphArray;

/**
 * A340798 Square array read by descending antidiagonals.  Let G be a simple labeled graph on n nodes.  T(n,k) is the number of ways to give G an acyclic orientation and a coloring function C:V(G) -&gt; {1,2,...,k} so that u-&gt;v implies C(u) &gt;= C(v) for all u,v in V(G), n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A340798 extends OrderColoringGraphArray {
  /** Construct the sequence. */
  public A340798() {
    super(Mode.ACYCLIC, false);
  }
}
