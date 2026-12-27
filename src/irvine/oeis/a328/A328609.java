package irvine.oeis.a328;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A328609 Number of compositions of n whose circularly adjacent parts are relatively prime.
 * @author Gregory Morse
 */
public class A328609 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A328609() {
    super(0, Rule.COPRIME, Shape.CIRCULAR);
  }
}
