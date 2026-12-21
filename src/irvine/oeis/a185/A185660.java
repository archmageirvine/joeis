package irvine.oeis.a185;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A185660 Numbers k such that (k^3 + 11*k) +/-1 is a twin prime pair.
 * @author Gregory Morse
 */
public class A185660 extends FilterSequence {

  /** Construct the sequence. */
  public A185660() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.pow(3).add(n.multiply(11)).subtract(1).isProbablePrime() && n.pow(3).add(n.multiply(11))
        .add(1).isProbablePrime());
  }
}
