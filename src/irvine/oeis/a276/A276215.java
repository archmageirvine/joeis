package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.transform.PowerRankSequence;

/**
 * A276215 Position of n^s in the joint ranking of {h^r} and {k^s}, where r = sqrt(2), s = sqrt(6), h &gt; 1, k &gt; 1.
 * @author Gregory Morse
 */
public class A276215 extends PowerRankSequence {

  /** Construct the sequence. */
  public A276215() {
    super(1, 1, -1, CR.valueOf(6).divide(CR.valueOf(2)).sqrt());
  }
}
