package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A167482 a(n)=n-1 if n is prime, otherwise a(n)=n+1.
 * @author Gregory Morse
 */
public class A167482 extends LambdaSequence {

  /** Construct the sequence. */
  public A167482() {
    super(1, n ->
      Z.valueOf(n).isProbablePrime() ? Z.valueOf(n).subtract(1) : Z.valueOf(n).add(1));
  }
}
