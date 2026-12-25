package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A365638 Triangular array read by rows: T(n, k) is the number of ways that a k-element transitive tournament can occur as a subtournament of a larger tournament on n labeled vertices.
 * @author Gregory Morse
 */
public class A365638 extends LambdaTriangle {

  /** Construct the sequence. */
  public A365638() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(Functions.FACTORIAL.z(k))
      .multiply(ScaledToeplitzTriangle.element(n, k, 0, 2)));
  }
}
