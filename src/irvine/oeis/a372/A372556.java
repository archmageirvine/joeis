package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.JacobsthalRepresentations.Minimum;

/**
 * A372556 a(n) = largest number k &lt;= A130249(n) for which A372555(n-A001045(k)) = A372555(n)-1, where A372555(n) is the least number of Jacobsthal numbers that add up to n.
 * @author Gregory Morse
 */
public class A372556 extends LambdaSequence {

  /** Construct the sequence. */
  public A372556() {
    this(new Minimum());
  }

  private A372556(final Minimum minimum) {
    super(0, n -> Z.valueOf(minimum.choice(Math.toIntExact(n))));
  }
}
