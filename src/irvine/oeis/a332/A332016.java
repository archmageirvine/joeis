package irvine.oeis.a332;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000567;

/**
 * A332016 Number of compositions (ordered partitions) of n into distinct octagonal numbers.
 * @author Gregory Morse
 */
public class A332016 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A332016() {
    super(new A000567().skip());
  }
}
