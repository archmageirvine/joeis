package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.transform.PowerRankSequence;

/**
 * A276213 Position of n^s in the joint ranking of {h^r} and {k^s}, where r = sqrt(3), s = sqrt(5), h &gt; 1, k &gt; 1.
 * @author Gregory Morse
 */
public class A276213 extends PowerRankSequence {

  /** Construct the sequence. */
  public A276213() {
    super(1, 1, -1, CR.valueOf(5).divide(CR.valueOf(3)).sqrt());
  }
}
