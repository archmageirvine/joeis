package irvine.oeis.a146;

import java.util.function.BiFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A146765 Triangle read by rows: expansion of p(x,n)=If[n == 0, 1, (x + 1)^n + 2^(n - 1)*Sum[Binomial[n, m]*x^m*(1 + x^(n - 2*m)), {m, 1, n - 1}]].
 * @author Gregory Morse
 */
public class A146765 extends LambdaTriangle {

  // Each interior coefficient receives contributions from m = k and m = n-k.
  A146765(final IntUnaryOperator shift, final BiFunction<Integer, Integer, Z> weight) {
    super(0, (n, k) -> k == 0 || k.equals(n) ? Z.ONE : Binomial.binomial(n, k)
      .add(weight.apply(n, k).add(weight.apply(n, n - k)).shiftLeft(shift.applyAsInt(n))));
  }

  /** Construct the sequence. */
  public A146765() {
    this(n -> n - 1, (n, k) -> Binomial.binomial(n, k));
  }
}
