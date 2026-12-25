package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A225213 Triangular array read by rows.  T(n,k) is the number of cycles in the digraph representation of all functions f:{1,2,...,n}-&gt;{1,2,...,n} that have length k; 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A225213 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A225213() {
    super(1, 1, 1, (n, j) -> new Q(Functions.FACTORIAL.z(Z.valueOf(j).subtract(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j)))).multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(j).longValueExact())).toZ());
  }
}
