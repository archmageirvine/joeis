package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000961;

/**
 * A331847 Number of compositions (ordered partitions) of n into distinct prime powers (1 excluded).
 * @author Gregory Morse
 */
public class A331847 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331847() {
    super(new A000961().skip());
  }
}
