package irvine.oeis.a184;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184177 Number of set partitions of {1,2,...,n} having no blocks of the form {i,i+1,i+2}.
 * @author Gregory Morse
 */
public class A184177 extends LambdaSequence {

  /** Construct the sequence. */
  public A184177() {
    super(0, n ->
      Integers.SINGLETON.sum(0, new Q(1, 3).multiply(n).floor().longValueExact(), j -> Z.NEG_ONE.pow(j)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(Z.TWO.multiply(j)), Z.valueOf(j)))
        .multiply(Functions.BELL.z(Z.valueOf(n).subtract(Z.THREE.multiply(j))))));
  }
}
