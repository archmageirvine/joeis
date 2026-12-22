package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.transform.PowerRankSequence;

/**
 * A276218 Position of n^r in the joint ranking of {h^r} and {k^s}, where r = sqrt(3), s = sqrt(6), h &gt; 1, k &gt; 1.
 * @author Gregory Morse
 */
public class A276218 extends PowerRankSequence {

  /** Construct the sequence. */
  public A276218() {
    super(1, 1, -1, CR.valueOf(3).divide(CR.valueOf(6)).sqrt());
  }
}
