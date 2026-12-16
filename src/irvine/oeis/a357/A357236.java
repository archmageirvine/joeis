package irvine.oeis.a357;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a001.A001358;

/**
 * A357236 Number of compositions (ordered partitions) of n into distinct semiprimes.
 * @author Gregory Morse
 */
public class A357236 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A357236() {
    super(new A001358());
  }
}
