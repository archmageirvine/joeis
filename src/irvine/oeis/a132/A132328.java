package irvine.oeis.a132;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A132328 a(n) = Product_{k&gt;0} (1+floor(n/3^k)).
 * @author Gregory Morse
 */
public class A132328 extends LambdaSequence {

  /** Construct the sequence. */
  public A132328() {
    super(0, n ->
      Integers.SINGLETON.product(1, Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(3, Z.valueOf(n))))
        .subtract(1).longValueExact(), k -> new Q(n, Z.THREE.pow(k)).floor().add(1)));
  }
}
