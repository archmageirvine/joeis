package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A350173 Write the square of 1st prime, then the 2nd prime, then the square of 3rd prime, alternately squaring or not.
 * @author Gregory Morse
 */
public class A350173 extends LambdaSequence {

  /** Construct the sequence. */
  public A350173() {
    super(1, n -> Functions.PRIME.z(n).pow(Z.valueOf(n).mod(Z.TWO).add(1)));
  }
}
