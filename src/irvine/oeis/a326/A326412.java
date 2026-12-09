package irvine.oeis.a326;

import irvine.oeis.InversionSequencePatterns;

/**
 * A326412 Number of inversion sequences of length n where all consecutive subsequences i,j,k satisfy i &gt;= j &lt;= k or i &lt;= j &gt;= k.
 * &lt;= k or i &lt;= j &gt;= k.
 * @author Gregory Morse
 */
public class A326412 extends InversionSequencePatterns {

  /** Construct the sequence. */
  public A326412() {
    super(Relation.GREATER_EQUAL, Relation.ANY, Relation.LESS_EQUAL);
  }
}
