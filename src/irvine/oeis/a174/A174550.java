package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006577;
import irvine.oeis.transform.RunLengthTransform;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A174550 Run lengths of 2 or larger for consecutive prime numbers in A006577.
 * @author Gregory Morse
 */
public class A174550 extends FilterSequence {

  /** Construct the sequence. */
  public A174550() {
    super(1, new RunLengthTransform(1, new SimpleTransformSequence(new A006577(), k -> k.isProbablePrime() ? Z.ONE : Z.ZERO)),
      (n, k) -> (n & 1) == 0 && k.compareTo(Z.ONE) > 0);
  }
}
