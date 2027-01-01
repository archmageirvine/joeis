package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A332103 Numbers not of the form floor(p/4) + 1, where p is a prime.
 * @author Gregory Morse
 */
public class A332103 extends FilterSequence {

  /** Construct the sequence. */
  public A332103() {
    super(1, new A001477(), k -> k.isZero() || (k.compareTo(Z.ONE) > 0 && !k.multiply(4).subtract(3).isProbablePrime() && !k.multiply(4).subtract(1).isProbablePrime()));
  }
}
