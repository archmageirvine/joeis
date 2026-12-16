package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000290;

/**
 * A331983 Number of compositions (ordered partitions) of n into distinct squares &gt; 1.
 * @author Gregory Morse
 */
public class A331983 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331983() {
    super(new A000290().skip(2));
  }
}
