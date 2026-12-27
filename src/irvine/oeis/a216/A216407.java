package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A216407 Sum of decimal digits not appearing in n.
 * @author Gregory Morse
 */
public class A216407 extends LambdaSequence {

  /** Construct the sequence. */
  public A216407() {
    super(0, n -> Z.valueOf(45 - n.toString().chars().distinct().map(c -> c - '0').sum()));
  }
}
