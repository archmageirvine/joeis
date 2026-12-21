package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A350171 Add 1 to the 1st prime, then write the 2nd prime, then add 1 to the 3rd prime, then write the 4th prime, etc., alternately adding a 1 or not.
 * @author Gregory Morse
 */
public class A350171 extends LambdaSequence {

  /** Construct the sequence. */
  public A350171() {
    super(1, n -> Functions.PRIME.z(n).add(Z.valueOf(n).mod(Z.TWO)));
  }
}
