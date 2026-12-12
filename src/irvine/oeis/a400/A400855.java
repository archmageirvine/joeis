package irvine.oeis.a400;

import irvine.math.group.ReducedTotientRange;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A400855 Values taken by A046073.
 * @author Gregory Morse
 */
public class A400855 extends FilterSequence {

  /** Construct the sequence. */
  public A400855() {
    super(new A000027(), ReducedTotientRange::containsSquareCount);
  }
}
