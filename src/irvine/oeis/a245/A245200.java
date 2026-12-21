package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A245200 Smallest positive solution to k == 0 mod 3 and k == 1 mod prime(n).
 * @author Gregory Morse
 */
public class A245200 extends LambdaSequence {

  /** Construct the sequence. */
  public A245200() {
    super(3, n -> {
      final Z p = Functions.PRIME.z(n);
      return p.mod(Z.THREE).equals(Z.ONE) ? p.multiply(2).add(1) : p.add(1);
    });
  }
}
