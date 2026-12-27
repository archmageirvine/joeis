package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A380891 If n mod 2 = 0 then a(n) = floor(n^(1/3)) else a(n) = floor(n^(4/3)).
 * @author Gregory Morse
 */
public class A380891 extends LambdaSequence {

  /** Construct the sequence. */
  public A380891() {
    super(0, n -> Z.valueOf(n).pow((n & 1) == 0 ? 1 : 4).root(3));
  }
}
