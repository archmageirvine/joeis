package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A319433 Take the Zeckendorf representation of n (A014417(n)), drop least significant bit, take the inverse Zeckendorf representation.
 * @author Gregory Morse
 */
public class A319433 extends LambdaSequence {

  /** Construct the sequence. */
  public A319433() {
    super(0, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Zeckendorf.decode(word.shiftRight(1));
    });
  }
}
