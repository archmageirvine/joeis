package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A217707 Numbers k such that both 4*k-1 and 4*k+1 are composite.
 * @author Gregory Morse
 */
public class A217707 extends FilterSequence {

  /** Construct the sequence. */
  public A217707() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!n.multiply(4).subtract(1).isProbablePrime()) && (!n.multiply(4).add(1).isProbablePrime()));
  }
}
