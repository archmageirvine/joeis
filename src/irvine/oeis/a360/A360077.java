package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A360077 Odd numbers k such that k mod (k-s) = 1, where s is the greatest square &lt; k.
 * @author Gregory Morse
 */
public class A360077 extends FilterSequence {

  /** Construct the sequence. */
  public A360077() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n -> n.mod(n.subtract(n.subtract(1).sqrt().pow(2))).equals(Z.valueOf(1)));
  }
}
