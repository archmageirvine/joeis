package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A130891 a(n) = n if n is not an odd prime number. Otherwise, a(n) = k*floor(n/10), where k is the smallest integer such that n &lt; 10^k.
 * @author Gregory Morse
 */
public class A130891 extends LambdaSequence {

  /** Construct the sequence. */
  public A130891() {
    super(0, n ->
      ((Z.valueOf(n).compareTo(Z.TWO) > 0) && Z.valueOf(n).abs().isProbablePrime()) ? new Q(n,
        10).floor().multiply(Math.max(1, Functions.DIGIT_LENGTH.i(10, Z.valueOf(n)))) : Z.valueOf(n));
  }
}
