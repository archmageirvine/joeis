package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.transform.PowerRankSequence;

/**
 * A276220 Position of the positive integer n in the joint ranking of {h} and {k^s}, where s=sqrt(2), h&gt;=1 and k&gt;=2.
 * @author Gregory Morse
 */
public class A276220 extends PowerRankSequence {

  /** Construct the sequence. */
  public A276220() {
    super(1, 0, -1, CR.ONE.divide(CR.SQRT2));
  }
}
