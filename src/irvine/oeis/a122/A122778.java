package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122778 a(n) = Sum_{k=0..n} A(n,k)*n^k where A(n,k) are Eulerian numbers.
 * @author Gregory Morse
 */
public class A122778 extends LambdaSequence {

  /** Construct the sequence. */
  public A122778() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, k -> Z.valueOf(n).pow(k).multiply(Integers.SINGLETON.sum(0, k,
        j -> Z.valueOf(-1).pow(j).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(j)))
        .multiply(Z.valueOf(k).subtract(j).add(1).pow(n))))));
  }
}
