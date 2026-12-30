package irvine.oeis.a273;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a216.A216520;

/**
 * A273442 Number of endofunctions on [2n] with exactly n cycles.
 * @author Gregory Morse
 */
public class A273442 extends LambdaSequence {

  /** Construct the sequence. */
  public A273442() {
    super(0, n -> A216520.count(Math.toIntExact(2 * n), Math.toIntExact(n), 0));
  }
}
