package irvine.oeis.a330;

import irvine.oeis.FactorizationImageSequence;

/**
 * A330997 Sorted list containing the least number with each possible nonzero number of factorizations into distinct factors &gt; 1.
 * @author Gregory Morse
 */
public class A330997 extends FactorizationImageSequence {

  /** Construct the sequence. */
  public A330997() {
    super(true, Mode.FIRST);
  }
}
