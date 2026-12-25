package irvine.oeis.a229;

import irvine.math.z.GeneralizedDelannoy;
import irvine.oeis.LambdaSequence;

/**
 * A229267 Number of lattice paths from {n}^n to {0}^n using steps that decrement one component or all components by 1.
 * @author Gregory Morse
 */
public class A229267 extends LambdaSequence {

  /** Construct the sequence. */
  public A229267() {
    super(0, n -> GeneralizedDelannoy.count(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
