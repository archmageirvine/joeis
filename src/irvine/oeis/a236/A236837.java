package irvine.oeis.a236;

import irvine.oeis.BinaryRemultiplicationSequence;

/**
 * A236837 The greatest inverse of A234741: a(n) = the largest k such that A234741(k) = n, and 0 if no such k exists.
 * exists.
 * @author Gregory Morse
 */
public class A236837 extends BinaryRemultiplicationSequence {

  /** Construct the sequence. */
  public A236837() {
    super(false, Statistic.MAXIMUM);
  }
}
