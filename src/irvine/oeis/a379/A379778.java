package irvine.oeis.a379;

import irvine.math.group.SubspaceDecompositions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A379778 Triangular array read by rows, T(n,k) is the number of n X n matrices over GF(2) that converge to an idempotent at rank k, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A379778 extends LambdaTriangle {

  /** Construct the sequence. */
  public A379778() {
    this(new SubspaceDecompositions(2));
  }

  private A379778(final SubspaceDecompositions decompositions) {
    super(0, (n, k) -> {
      final long d = n - k;
      return decompositions.split(n, k).multiply(Z.ONE.shiftLeft(d * (d - 1)));
    });
  }
}
