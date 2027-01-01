package irvine.oeis.a159;

import irvine.oeis.PartialSumSequence;

/**
 * A159926 The sum of all terms in row 1 through m of triangle A159924.
 * @author Gregory Morse
 */
public class A159926 extends PartialSumSequence {

  /** Construct the sequence. */
  public A159926() {
    super(1, new A159925());
  }
}
