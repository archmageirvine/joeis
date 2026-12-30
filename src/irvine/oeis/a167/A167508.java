package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A167508 Number of different letters in the French spelling of the number n.
 * @author Gregory Morse
 */
public class A167508 extends LambdaSequence {

  /** Construct the sequence. */
  public A167508() {
    super(0, n -> Z.valueOf(A167507.letters(Math.toIntExact(n)).chars().distinct().count()));
  }
}
