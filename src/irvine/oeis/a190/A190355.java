package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A190355 Numbers n such that d(n-1)=d(n+1)=12 where d(k)=A000005(k) (number of divisors of k).
 * @author Gregory Morse
 */
public class A190355 extends FilterSequence {

  /** Construct the sequence. */
  public A190355() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      Functions.SIGMA.z(0, n.subtract(1)).equals(Z.valueOf(12)) && Functions.SIGMA.z(0, n
        .add(1)).equals(Z.valueOf(12)));
  }
}
