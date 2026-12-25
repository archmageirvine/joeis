package irvine.oeis.a299;

import irvine.oeis.base.UniformHypergraphCounts;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A299471 Regular triangle where T(n,k) is the number of labeled k-uniform hypergraphs spanning n vertices.
 * @author Gregory Morse
 */
public class A299471 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A299471() {
    super(1, 1, 1, new UniformHypergraphCounts()::spanning);
  }
}
