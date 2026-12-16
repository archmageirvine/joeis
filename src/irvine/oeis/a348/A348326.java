package irvine.oeis.a348;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000290;

/**
 * A348326 Number of compositions (ordered partitions) of n into two or more distinct squares.
 * @author Gregory Morse
 */
public class A348326 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A348326() {
    super(new A000290().skip(), k -> k >= 2);
  }
}
