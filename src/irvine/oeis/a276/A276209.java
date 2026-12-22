package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.transform.PowerRankSequence;

/**
 * A276209 Position of n^s in the joint ranking of {h^r} and {k^s}, where r = sqrt(2), s = sqrt(3), h &gt; 1, k &gt; 1.
 * @author Gregory Morse
 */
public class A276209 extends PowerRankSequence {

  /** Construct the sequence. */
  public A276209() {
    super(1, 1, -1, CR.valueOf(3).divide(CR.valueOf(2)).sqrt());
  }
}
