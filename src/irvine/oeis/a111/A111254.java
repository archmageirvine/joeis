package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A111254 a(n) = Prime[n+2]+Prime[n]+1.
 * @author Gregory Morse
 */
public class A111254 extends LambdaSequence {

  /** Construct the sequence. */
  public A111254() {
    super(1, n -> Functions.PRIME.z(Z.valueOf(n).add(2)).add(Functions.PRIME.z(n)).add(1));
  }
}
