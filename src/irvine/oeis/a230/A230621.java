package irvine.oeis.a230;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A230621 Number of permutations of [n] with exactly two (possibly overlapping) occurrences of the consecutive step pattern {up}^2.
 * @author Gregory Morse
 */
public class A230621 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A230621() {
    super(0, 2, "UU");
  }
}
