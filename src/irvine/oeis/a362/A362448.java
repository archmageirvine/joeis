package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.a231.A231169;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A362448 Triangle T(n,k) (n &gt;= 0, 0 &lt;= k &lt;= n) read by rows: T(n,k) = 1 if the English names for n and k have a letter in common, otherwise 0.
 * @author Gregory Morse
 */
public class A362448 extends LambdaTriangle {

  /** Construct the sequence. */
  public A362448() {
    super(0, (n, k) -> (A231169.mask(n) & A231169.mask(k)) == 0 ? Z.ZERO : Z.ONE);
  }
}
