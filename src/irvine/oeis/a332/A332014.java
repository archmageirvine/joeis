package irvine.oeis.a332;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000384;

/**
 * A332014
 * @author Gregory Morse
 */
public class A332014 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A332014() {
    super(new A000384().skip());
  }
}
