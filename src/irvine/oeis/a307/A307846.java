package irvine.oeis.a307;

import irvine.math.graph.CountSimplePaths;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a292.A292707;

/**
 * A307846 Number of (undirected) cycles in the n-Sierpinski carpet graph.
 * @author Georg Fischer
 */
public class A307846 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param cycles count cycles rather than paths
   * @param spanning require all vertices
   */
  protected A307846(final boolean cycles, final boolean spanning) {
    super(1, n -> new CountSimplePaths(A292707.carpet(n), cycles, spanning).count());
  }

  /** Construct the sequence. */
  public A307846() {
    this(true, false);
  }
}
