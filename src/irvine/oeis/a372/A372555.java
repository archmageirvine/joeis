package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.JacobsthalRepresentations.Minimum;

/**
 * A372555 Least number of Jacobsthal numbers that add up to n.
 * @author Gregory Morse
 */
public class A372555 extends LambdaSequence {

  /** Construct the sequence. */
  public A372555() {
    this(new Minimum());
  }

  private A372555(final Minimum minimum) {
    super(0, n -> Z.valueOf(minimum.count(Math.toIntExact(n))));
  }
}
