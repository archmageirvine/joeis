package irvine.oeis.a218;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a213.A213715;

/**
 * A218541 First differences of A213715.
 * @author Gregory Morse
 */
public class A218541 extends DifferenceSequence {

  /** Construct the sequence. */
  public A218541() {
    super(0, new A213715());
  }
}
