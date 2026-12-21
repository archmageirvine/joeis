package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.transform.PowerRankSequence;

/**
 * A276210 Position of n^r in the joint ranking of {h^r} and {k^s}, where r = sqrt(2), s = sqrt(3), h &gt; 1, k &gt; 1.
 * @author Gregory Morse
 */
public class A276210 extends PowerRankSequence {

  /** Construct the sequence. */
  public A276210() {
    super(1, 1, -1, CR.valueOf(2).divide(CR.valueOf(3)).sqrt());
  }
}
