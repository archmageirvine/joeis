package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A256880 n*n!/round(n/2).
 * @author Gregory Morse
 */
public class A256880 extends LambdaSequence {

  /** Construct the sequence. */
  public A256880() {
    super(1, n -> Functions.FACTORIAL.z(n).multiply(n).divide((n + 1) / 2));
  }
}
