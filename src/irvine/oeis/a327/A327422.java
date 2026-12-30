package irvine.oeis.a327;

import irvine.math.cr.CR;
import irvine.oeis.FilterNumberSequence;

/**
 * A327422 Positive integers k such that tan(k) &gt; 0 (or equivalently, cot(k) &gt; 0).
 * @author Gregory Morse
 */
public class A327422 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A327422() {
    super(1, 1, k -> CR.valueOf(k).multiply(2).sin().compareTo(CR.ZERO) > 0);
  }
}
