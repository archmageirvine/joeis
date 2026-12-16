package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a005.A005117;

/**
 * A331846 Number of compositions (ordered partitions) of n into distinct squarefree parts.
 * @author Gregory Morse
 */
public class A331846 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331846() {
    super(new A005117());
  }
}
