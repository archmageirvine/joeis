package irvine.oeis.a165;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165448 Product of prime numbers between 2^n+1 and 2^(n+1), inclusive.
 * @author Gregory Morse
 */
public class A165448 extends LambdaSequence {

  /** Construct the sequence. */
  public A165448() {
    super(0, n ->
      Integers.SINGLETON.product(Z.ONE.shiftLeft(n).add(1).longValueExact(), Z.TWO.pow(Z.valueOf(n)
        .add(1)).longValueExact(), i -> Z.valueOf(i).isProbablePrime() ? Z.valueOf(i) : Z.ONE));
  }
}
