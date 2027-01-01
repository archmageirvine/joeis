package irvine.oeis.a275;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a265.A265908;

/**
 * A275963 First differences of A265908; second differences of A265907.
 * @author Gregory Morse
 */
public class A275963 extends DifferenceSequence {

  /** Construct the sequence. */
  public A275963() {
    super(1, new A265908());
  }
}
