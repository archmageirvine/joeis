package irvine.oeis.a328;

import irvine.oeis.InversionSequencePatterns;

/**
 * A328409 Number of inversion sequences of length n where all consecutive subsequences i,j,k satisfy i &gt; j &lt; k or i &lt;= j &gt;= k.
 * k or i &lt;= j &gt;= k.
 * @author Gregory Morse
 */
public class A328409 extends InversionSequencePatterns {

  /** Construct the sequence. */
  public A328409() {
    super(Relation.GREATER_EQUAL, Relation.GREATER_EQUAL, Relation.LESS);
  }
}
