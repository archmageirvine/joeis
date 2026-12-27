package irvine.oeis.a378;

import irvine.math.group.SubspaceDecompositions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A378666 Triangular array read by rows: T(n,k) is the number of n X n idempotent matrices over GF(3) having rank k, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A378666 extends LambdaTriangle {

  /** Construct the sequence. */
  public A378666() {
    super(0, new SubspaceDecompositions(3)::split);
  }
}
