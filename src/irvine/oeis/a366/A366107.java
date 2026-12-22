package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A366107 a(n) = Sum_{i=0..floor(q(n)/3)} binomial(n-3*(i+1), q(n)-3*i) with q(n) = ceiling((n-3)/2).
 * @author Gregory Morse
 */
public class A366107 extends LambdaSequence {

  /** Construct the sequence. */
  public A366107() {
    super(3, n ->
      Integers.SINGLETON.sum(0, new Q(new Q(Z.valueOf(n).subtract(3), 2).ceiling(),
        3).floor().longValueExact(), i -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(Z.valueOf(i).add(1)
        .multiply(3)), new Q(Z.valueOf(n).subtract(3), 2).ceiling().subtract(Z.THREE.multiply(i)))));
  }
}
