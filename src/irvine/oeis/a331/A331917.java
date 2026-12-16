package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a018.A018252;

/**
 * A331917 Number of compositions (ordered partitions) of n into distinct nonprime parts.
 * @author Gregory Morse
 */
public class A331917 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331917() {
    super(new A018252());
  }
}
