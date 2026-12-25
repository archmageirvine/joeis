package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A362961 a(n) = Sum_{b=0..floor(sqrt(n)), n-b^2 is square} b.
 * @author Gregory Morse
 */
public class A362961 extends LambdaSequence {

  /** Construct the sequence. */
  public A362961() {
    super(1, n -> Integers.SINGLETON.sum(1, Functions.SQRT.l(n),
      k -> Z.valueOf(n - k * k).isSquare() ? Z.valueOf(k) : Z.ZERO));
  }
}
