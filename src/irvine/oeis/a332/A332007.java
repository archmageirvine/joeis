package irvine.oeis.a332;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000326;

/**
 * A332007 Number of compositions (ordered partitions) of n into distinct pentagonal numbers.
 * @author Gregory Morse
 */
public class A332007 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A332007() {
    super(new A000326().skip());
  }
}
