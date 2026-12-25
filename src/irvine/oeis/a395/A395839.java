package irvine.oeis.a395;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A395839 G.f. 10*C(x)^2 - C(x), where C(x) = 1 + x*C(x)^2 is the g.f. of the Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A395839 extends LambdaSequence {

  /** Construct the sequence. */
  public A395839() {
    super(0, n -> Functions.CATALAN.z(n + 1).multiply(10).subtract(Functions.CATALAN.z(n)));
  }
}
