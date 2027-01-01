package irvine.oeis.a134;

import irvine.oeis.DifferenceSequence;

/**
 * A134768 First differences of variant of permutational numbers A134750 .
 * @author Gregory Morse
 */
public class A134768 extends DifferenceSequence {

  /** Construct the sequence. */
  public A134768() {
    super(1, new A134750());
  }
}
