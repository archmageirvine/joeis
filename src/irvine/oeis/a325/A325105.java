package irvine.oeis.a325;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a306.A306299;

/**
 * A325105 Number of binary carry-connected subsets of {1...n}.
 * @author Gregory Morse
 */
public class A325105 extends PartialSumSequence {

  /** Construct the sequence. */
  public A325105() {
    super(0, new A306299());
  }
}
