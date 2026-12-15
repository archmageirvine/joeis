package irvine.oeis.a339;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000290;

/**
 * A339430
 * @author Gregory Morse
 */
public class A339430 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A339430() {
    super(new A000290().skip(), k -> (k & 1) == 0);
  }
}
