package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.transform.PowerRankSequence;

/**
 * A276217 Position of n^s in the joint ranking of {h^r} and {k^s}, where r = sqrt(3), s = sqrt(6), h &gt; 1, k &gt; 1.
 * @author Gregory Morse
 */
public class A276217 extends PowerRankSequence {

  /** Construct the sequence. */
  public A276217() {
    super(1, 1, -1, CR.valueOf(6).divide(CR.valueOf(3)).sqrt());
  }
}
