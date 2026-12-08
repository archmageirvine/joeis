package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.oeis.a005.A005940;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324395 a(n) = A017666(A005940(1+n)), where A005940 is the Doudna sequence and A017666(n) = n/gcd(n,sigma(n)).
 * @author Gregory Morse
 */
public class A324395 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324395() {
    super(0, new A005940(), v -> v.divide(v.gcd(Functions.SIGMA1.z(v))));
  }
}
