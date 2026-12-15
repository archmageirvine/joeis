package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000578;

/**
 * A331845
 * @author Gregory Morse
 */
public class A331845 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331845() {
    super(new A000578().skip());
  }
}
