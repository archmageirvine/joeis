package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000290;

/**
 * A331844
 * @author Gregory Morse
 */
public class A331844 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331844() {
    super(new A000290().skip());
  }
}
