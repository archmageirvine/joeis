package irvine.oeis.a332;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a001.A001844;

/**
 * A332006 Number of compositions (ordered partitions) of n into distinct centered square numbers.
 * @author Gregory Morse
 */
public class A332006 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A332006() {
    super(new A001844());
  }
}
