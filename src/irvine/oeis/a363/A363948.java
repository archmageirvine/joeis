package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.closure.MultiplicativeClosureSequence;

/**
 * A363948 Numbers whose prime indices have mean &lt; 3/2.
 * @author Gregory Morse
 */
public class A363948 extends Sequence1 {

  // Each odd prime of index k requires 2k-3 factors of 2 to reach
  // mean 3/2. One further factor gives the strict inequality.
  private final MultiplicativeClosureSequence mProducts = new MultiplicativeClosureSequence(
    new LambdaSequence(1, k -> k == 1 ? Z.TWO : Functions.PRIME.z(k).shiftLeft(2 * k - 3)));

  @Override
  public Z next() {
    return mProducts.next().multiply2();
  }
}
