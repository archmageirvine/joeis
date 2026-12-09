package irvine.oeis.a328;

import irvine.oeis.InversionSequencePatterns;

/**
 * A328425 Number of inversion sequences of length n where all consecutive subsequences i,j,k satisfy i &lt; j &gt; k or i &gt;= j &lt;= k.
 * k or i &gt;= j &lt;= k.
 * @author Gregory Morse
 */
public class A328425 extends InversionSequencePatterns {

  /** Construct the sequence. */
  public A328425() {
    super(Relation.GREATER, Relation.LESS_EQUAL, Relation.LESS_EQUAL);
  }
}
