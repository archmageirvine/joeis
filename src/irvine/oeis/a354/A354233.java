package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A354233 Least number with n runs in ordered prime signature.
 * @author Gregory Morse
 */
public class A354233 extends LambdaSequence {

  /** Construct the sequence. */
  public A354233() {
    super(0, n ->
      Integers.SINGLETON.product(1, n, i -> Functions.PRIME.z(i).pow(Z.valueOf(n)
        .subtract(i).isEven() ? Z.ONE : Z.TWO)));
  }
}
