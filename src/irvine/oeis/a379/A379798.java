package irvine.oeis.a379;

import irvine.oeis.DifferenceSequence;

/**
 * A379798 First differences of A379797.
 * @author Gregory Morse
 */
public class A379798 extends DifferenceSequence {

  /** Construct the sequence. */
  public A379798() {
    super(1, new A379797());
  }
}
