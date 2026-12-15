package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000961;

/**
 * A331925
 * @author Gregory Morse
 */
public class A331925 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331925() {
    super(new A000961());
  }
}
