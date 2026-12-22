package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358992 a(n) is the number of digits in the product of the first n odd numbers not divisible by 5.
 * @author Gregory Morse
 */
public class A358992 extends LambdaSequence {

  /** Construct the sequence. */
  public A358992() {
    super(0, n ->
      Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(10, Integers.SINGLETON.product(1, n,
        i -> Z.valueOf(2).multiply(i).add(new Q(Z.valueOf(i).subtract(3), 4).floor().multiply(2))
        .add(1))))));
  }
}
