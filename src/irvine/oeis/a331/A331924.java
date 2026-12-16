package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a002.A002808;

/**
 * A331924 Number of compositions (ordered partitions) of n into distinct composite parts.
 * @author Gregory Morse
 */
public class A331924 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331924() {
    super(new A002808());
  }
}
