package irvine.oeis.a348;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a053.A053525;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A348436 Triangle read by rows. T(n,k) is the number of labeled threshold graphs on n vertices with k components, for 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A348436 extends LambdaTriangle {

  private A348436(final DirectSequence graphs) {
    super(1, 1, 1, (n, k) -> n.equals(k) ? Z.ONE : Binomial.binomial(n, k - 1).multiply(graphs.a(n - k + 1)));
  }

  /** Construct the sequence. */
  public A348436() {
    this(DirectSequence.create(new A053525()));
  }
}
