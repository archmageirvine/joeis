package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a011.A011557;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280828 Numbers k of the form 2*10^m + 2 such that 10^k + 9 is prime.
 * @author Georg Fischer
 */
public class A280828 extends FilterSequence {

  /** Construct the sequence. */
  public A280828() {
    super(1, new SimpleTransformSequence(new A011557(), t -> t.multiply2().add(2)), k -> Z.TEN.pow(k).add(9).isProbablePrime());
  }
}
