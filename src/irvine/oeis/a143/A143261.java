package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A143261 Triangle read by rows: binary reversed Gray code of binomial(n,m).
 * @author Gregory Morse
 */
public class A143261 extends LambdaTriangle {

  /** Construct the sequence. */
  public A143261() {
    super(0, (n, k) -> Functions.REVERSE.z(2, Functions.GRAY_ENCODE.z(Binomial.binomial(n, k))));
  }
}
