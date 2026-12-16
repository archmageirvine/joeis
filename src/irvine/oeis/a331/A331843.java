package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000217;

/**
 * A331843 Number of compositions (ordered partitions) of n into distinct triangular numbers.
 * @author Gregory Morse
 */
public class A331843 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331843() {
    super(new A000217().skip());
  }
}
