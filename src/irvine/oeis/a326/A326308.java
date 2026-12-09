package irvine.oeis.a326;

import irvine.oeis.InversionSequencePatterns;

/**
 * A326308 Number of inversion sequences of length n where all consecutive subsequences i,j,k satisfy i &gt; j &lt; k or i &lt; j &gt; k.
 * k or i &lt; j &gt; k.
 * @author Gregory Morse
 */
public class A326308 extends InversionSequencePatterns {

  /** Construct the sequence. */
  public A326308() {
    super(Relation.GREATER, Relation.NONE, Relation.LESS);
  }
}
