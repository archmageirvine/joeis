package irvine.oeis.a236;

import irvine.oeis.BinaryRemultiplicationSequence;

/**
 * A236853 a(n) = Number of times n occurs in A234742.
 * @author Gregory Morse
 */
public class A236853 extends BinaryRemultiplicationSequence {

  /** Construct the sequence. */
  public A236853() {
    super(true, Statistic.COUNT);
  }
}
