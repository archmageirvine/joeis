package irvine.oeis.a141;

import irvine.oeis.PartialSumSequence;

/**
 * A141740 Cumulative sum of the rows of triangle A141728.
 * @author Gregory Morse
 */
public class A141740 extends PartialSumSequence {

  /** Construct the sequence. */
  public A141740() {
    super(0, new A141731());
  }
}
