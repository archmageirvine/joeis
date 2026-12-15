package irvine.oeis.a339;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000040;

/**
 * A339433
 * @author Gregory Morse
 */
public class A339433 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A339433() {
    super(new A000040(), k -> (k & 1) != 0);
  }
}
