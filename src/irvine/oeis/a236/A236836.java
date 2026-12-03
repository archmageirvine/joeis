package irvine.oeis.a236;

import irvine.oeis.BinaryRemultiplicationSequence;

/**
 * A236836 The least inverse of A234741: a(n) = the smallest k such that A234741(k) = n, and 0 if no such k exists.
 * @author Gregory Morse
 */
public class A236836 extends BinaryRemultiplicationSequence {

  /** Construct the sequence. */
  public A236836() {
    super(false, Statistic.MINIMUM);
  }
}
