package irvine.oeis.a236;

import irvine.oeis.BinaryRemultiplicationSequence;

/**
 * A236833 a(n) = number of times n occurs in A234741.
 * @author Gregory Morse
 */
public class A236833 extends BinaryRemultiplicationSequence {

  /** Construct the sequence. */
  public A236833() {
    super(false, Statistic.COUNT);
  }
}
