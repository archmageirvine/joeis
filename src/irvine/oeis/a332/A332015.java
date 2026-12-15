package irvine.oeis.a332;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000566;

/**
 * A332015
 * @author Gregory Morse
 */
public class A332015 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A332015() {
    super(new A000566().skip());
  }
}
