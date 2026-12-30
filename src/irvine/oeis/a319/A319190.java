package irvine.oeis.a319;

import irvine.math.graph.RegularHypergraphs;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319190 Number of regular hypergraphs spanning n vertices.
 * @author Gregory Morse
 */
public class A319190 extends LambdaSequence {

  /** Construct the sequence. */
  public A319190() {
    super(0, n -> n == 0 ? Z.ONE : new RegularHypergraphs(1, Math.toIntExact(n)).regular(Math.toIntExact(n)).subtract(1));
  }
}
