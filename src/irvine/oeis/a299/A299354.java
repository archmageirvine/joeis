package irvine.oeis.a299;

import irvine.oeis.base.UniformHypergraphCounts;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A299354 Regular triangle where T(n,k) is the number of labeled connected k-uniform hypergraphs spanning n vertices.
 * @author Gregory Morse
 */
public class A299354 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A299354() {
    super(1, 1, 1, new UniformHypergraphCounts()::connected);
  }
}
